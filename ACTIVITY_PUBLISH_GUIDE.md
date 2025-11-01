# 活动发布服务使用指南

## 概述

本文档介绍如何使用 `ActivityPublishServiceImpl` 实现运营人员后台配置活动的完整流程。

## 业务场景

假设我们要配置一个 **"新用户注册即送10元无门槛券"** 的活动。

## 完整流程（4个步骤）

### 第1步：创建优惠券种类（Kind/Template）

运营先要定义"10元无门槛券"这个奖励本身是什么。

**接口**：`ActivityPublishService.createCouponKind()`

**示例代码**：

```java
CouponKindCreateReq couponKindReq = new CouponKindCreateReq();
couponKindReq.setName("新人专享10元无门槛券");
couponKindReq.setCouponType(1);  // 1-代金券
couponKindReq.setPrice(1000L);   // 1000分 = 10元
couponKindReq.setRules("{\"min_spend\": 0}");  // 无门槛
couponKindReq.setEffectTime(2592000000L);  // 30天有效（毫秒）

CouponKindResp couponKindResp = activityPublishService.createCouponKind(couponKindReq);
Long couponKindId = couponKindResp.getCouponKindId();  // 例如: 101
```

**对应数据表**：`coupon_kind`

**插入记录示例**：
```sql
INSERT INTO coupon_kind VALUES (
    101,                           -- coupon_kind_id (自动生成)
    '新人专享10元无门槛券',         -- name
    1,                             -- coupon_type (1-代金券)
    1000,                          -- price (单位：分)
    '{"min_spend": 0}',           -- rules (无门槛)
    2592000000,                    -- effect_time (30天，单位：毫秒)
    NOW(),                         -- create_time
    NOW()                          -- update_time
);
```

---

### 第2步：创建活动配置（Activity Config）

创建一个专门用于"拉新"的活动。

**接口**：`ActivityPublishService.createActivityConfig()`

**示例代码**：

```java
ActivityConfigCreateReq activityConfigReq = new ActivityConfigCreateReq();
activityConfigReq.setActivityCode("NEW_USER_2024_Q4");  // 唯一业务编码
activityConfigReq.setActivityTitle("2024年第四季度新人好礼活动");
activityConfigReq.setActivityType(1);  // 1-新人活动
activityConfigReq.setStartTime(1698768000000L);  // 活动开始时间戳
activityConfigReq.setEndTime(1706544000000L);    // 活动结束时间戳

Long activityConfigId = activityPublishService.createActivityConfig(activityConfigReq);
// 返回例如: 888
```

**对应数据表**：`activity_config`

**插入记录示例**：
```sql
INSERT INTO activity_config VALUES (
    888,                           -- activity_config_id (自动生成)
    'NEW_USER_2024_Q4',           -- activity_code
    '2024年第四季度新人好礼活动',  -- activity_title
    1,                             -- activity_type (1-新人活动)
    1,                             -- status (1-待发布)
    1698768000000,                 -- start_time
    1706544000000,                 -- end_time
    NOW(),                         -- create_time
    NOW()                          -- update_time
);
```

---

### 第3步：关联活动与奖励并设置库存

**这是最关键的一步**，它告诉系统"活动888"要发放"券101"，并且总共只有50000张。

**接口**：`ActivityPublishService.createActivityReward()`

**示例代码**：

```java
ActivityRewardCreateReq activityRewardReq = new ActivityRewardCreateReq();
activityRewardReq.setActivityId(888L);      // 关联到活动
activityRewardReq.setRewardId(101L);        // 关联到优惠券模板
activityRewardReq.setRewardType(1);         // 1-优惠券
activityRewardReq.setStockTotal(50000);     // 总库存50000张
activityRewardReq.setRule("{\"user_type\": \"NEW_USER\", \"limit_per_user\": 1}");

Long activityRewardId = activityPublishService.createActivityReward(activityRewardReq);
```

**对应数据表**：`activity_reward`

**插入记录示例**：
```sql
INSERT INTO activity_reward VALUES (
    NULL,                          -- activity_reward_id (自动生成)
    888,                           -- activity_id (关联活动)
    101,                           -- reward_id (关联优惠券种类)
    1,                             -- reward_type (1-优惠券)
    50000,                         -- stock_total (总库存)
    50000,                         -- stock_remain (初始剩余库存等于总库存)
    '{"user_type": "NEW_USER", "limit_per_user": 1}',  -- rule (规则引擎输入源)
    NOW(),                         -- create_time
    NOW()                          -- update_time
);
```

**规则说明**：`rule` 字段的JSON就是规则引擎的输入源，定义了发放规则：
- `user_type: NEW_USER` - 仅限新用户
- `limit_per_user: 1` - 每人限领1张

---

### 第4步：发布活动

运营确认所有配置无误后，点击"发布"。

**接口**：`ActivityPublishService.publishActivity()`

**示例代码**：

```java
ActivityPublishReq publishReq = new ActivityPublishReq();
publishReq.setActivityConfigId(888L);
publishReq.setOperatorId(1001L);  // 操作人ID
publishReq.setRemark("运营人员张三发布");

ActivityPublishResp publishResp = activityPublishService.publishActivity(publishReq);

if (publishResp.getSuccess()) {
    System.out.println("活动发布成功！");
    System.out.println("活动ID: " + publishResp.getActivityConfigId());
    System.out.println("活动编码: " + publishResp.getActivityCode());
    System.out.println("活动状态: " + publishResp.getStatus());  // 2-进行中
}
```

**对应数据表**：`activity_config`

**更新记录**：
```sql
UPDATE activity_config 
SET status = 2,              -- 2-进行中
    update_time = NOW()
WHERE activity_config_id = 888;
```

---

## 一站式创建并发布（快捷方法）

如果不需要分步操作，可以使用一站式接口，一次完成所有步骤：

**接口**：`ActivityPublishService.createAndPublishActivity()`

**示例代码**：

```java
// 第1步：准备优惠券种类请求
CouponKindCreateReq couponKindReq = new CouponKindCreateReq();
couponKindReq.setName("新人专享10元无门槛券");
couponKindReq.setCouponType(1);
couponKindReq.setPrice(1000L);
couponKindReq.setRules("{\"min_spend\": 0}");
couponKindReq.setEffectTime(2592000000L);

// 第2步：准备活动配置请求
ActivityConfigCreateReq activityConfigReq = new ActivityConfigCreateReq();
activityConfigReq.setActivityCode("NEW_USER_2024_Q4");
activityConfigReq.setActivityTitle("2024年第四季度新人好礼活动");
activityConfigReq.setActivityType(1);
activityConfigReq.setStartTime(1698768000000L);
activityConfigReq.setEndTime(1706544000000L);

// 第3步：准备活动奖励请求（不需要填activityId和rewardId，会自动填充）
ActivityRewardCreateReq activityRewardReq = new ActivityRewardCreateReq();
activityRewardReq.setStockTotal(50000);
activityRewardReq.setRule("{\"user_type\": \"NEW_USER\", \"limit_per_user\": 1}");

// 一键创建并发布
ActivityPublishResp publishResp = activityPublishService.createAndPublishActivity(
    couponKindReq,
    activityConfigReq,
    activityRewardReq
);

System.out.println("活动一站式创建并发布完成！");
System.out.println("发布结果: " + publishResp.getSuccess());
System.out.println("活动ID: " + publishResp.getActivityConfigId());
```

---

## 架构设计亮点

### 1. **工厂方法模式**

使用工厂类实现对象创建和转换，职责清晰：

- `CouponKindFactory` - 优惠券种类对象的创建和转换
- `ActivityConfigFactory` - 活动配置对象的创建和转换
- `ActivityRewardFactory` - 活动奖励对象的创建和转换

### 2. **领域驱动设计（DDD）**

- **Domain层**：领域模型包含业务逻辑（如 `ActivityConfig.publish()`）
- **Infrastructure层**：负责数据持久化（Converter、Repository实现、Mapper）
- **App层**：应用服务协调领域对象和基础设施

### 3. **分层架构**

```
coupon-client        (对外API接口定义)
    ↓
coupon-app          (应用服务层 - ActivityPublishServiceImpl)
    ↓
coupon-domain       (领域模型层 - CouponKind, ActivityConfig, ActivityReward)
    ↓
coupon-infrastructure  (基础设施层 - Repository实现, Mapper, PO)
```

### 4. **关键特性**

- ✅ **事务保证**：所有方法都加了 `@Transactional`
- ✅ **领域验证**：领域模型自身包含验证逻辑（如 `isValid()`, `canPublish()`）
- ✅ **状态管理**：通过领域模型管理状态变更（如 `publish()`, `pause()`, `end()`）
- ✅ **库存控制**：支持乐观锁扣减库存
- ✅ **规则引擎准备**：`rule` 字段存储JSON格式的规则，为后续规则引擎集成做准备

---

## 数据库表关系

```
coupon_kind (优惠券种类表)
    ↑
    | (通过 activity_reward.reward_id 关联)
    |
activity_reward (活动奖励表) ← 库存在这里管理
    ↑
    | (通过 activity_reward.activity_id 关联)
    |
activity_config (活动配置表)
```

---

## 后续扩展

1. **规则引擎集成**：读取 `activity_reward.rule` 字段，使用 Drools 进行规则校验
2. **渠道管理**：使用 `activity_channel_relation` 和 `promotion_channel` 表
3. **用户领取**：使用 `coupon_customer` 表记录用户领取记录
4. **消费记录**：使用 `coupon_consume_detail` 表记录优惠券使用情况
5. **参与记录**：使用 `activity_record` 表记录用户参与活动的记录

---

## 总结

通过 `ActivityPublishServiceImpl`，运营人员可以：

1. ✅ 创建优惠券模板（券种）
2. ✅ 创建活动配置
3. ✅ 设置活动奖励和库存
4. ✅ 发布活动

整个流程通过工厂方法模式和DDD设计，代码结构清晰，易于维护和扩展。

