# 活动发布功能使用说明

## 🎯 快速开始

本项目实现了完整的**运营人员后台配置活动**流程，支持优惠券营销活动的创建、配置和发布。

## 📚 文档导航

1. **[使用指南](ACTIVITY_PUBLISH_GUIDE.md)** - 详细的使用教程和代码示例
2. **[实现总结](IMPLEMENTATION_SUMMARY.md)** - 完整的技术实现说明
3. **[示例代码](coupon-app/src/main/java/com/spotlight/coupon/app/example/ActivityPublishExample.java)** - 可运行的示例

## 🚀 核心功能

### 阶段一：后台配置阶段

运营人员通过以下4个步骤完成活动配置：

```
第1步: 创建优惠券种类 (coupon_kind)
   ↓
第2步: 创建活动配置 (activity_config)
   ↓
第3步: 关联活动与奖励，设置库存 (activity_reward) ⭐核心
   ↓
第4步: 发布活动 (状态改为"进行中")
```

## 💻 使用示例

### 方式1：分步操作

```java
@Resource
private ActivityPublishService activityPublishService;

// 第1步：创建优惠券种类
CouponKindCreateReq couponKindReq = new CouponKindCreateReq();
couponKindReq.setName("新人专享10元无门槛券");
couponKindReq.setCouponType(1);  // 1-代金券
couponKindReq.setPrice(1000L);   // 10元
couponKindReq.setRules("{\"min_spend\": 0}");
couponKindReq.setEffectTime(2592000000L);  // 30天
CouponKindResp couponKind = activityPublishService.createCouponKind(couponKindReq);

// 第2步：创建活动配置
ActivityConfigCreateReq activityReq = new ActivityConfigCreateReq();
activityReq.setActivityCode("NEW_USER_2024_Q4");
activityReq.setActivityTitle("新人好礼活动");
activityReq.setActivityType(1);  // 1-新人活动
activityReq.setStartTime(1698768000000L);
activityReq.setEndTime(1706544000000L);
Long activityId = activityPublishService.createActivityConfig(activityReq);

// 第3步：关联活动与奖励
ActivityRewardCreateReq rewardReq = new ActivityRewardCreateReq();
rewardReq.setActivityId(activityId);
rewardReq.setRewardId(couponKind.getCouponKindId());
rewardReq.setRewardType(1);  // 1-优惠券
rewardReq.setStockTotal(50000);  // 5万张
rewardReq.setRule("{\"user_type\": \"NEW_USER\", \"limit_per_user\": 1}");
activityPublishService.createActivityReward(rewardReq);

// 第4步：发布活动
ActivityPublishReq publishReq = new ActivityPublishReq();
publishReq.setActivityConfigId(activityId);
publishReq.setOperatorId(1001L);
ActivityPublishResp resp = activityPublishService.publishActivity(publishReq);
```

### 方式2：一站式操作

```java
ActivityPublishResp resp = activityPublishService.createAndPublishActivity(
    couponKindReq,        // 优惠券种类请求
    activityConfigReq,    // 活动配置请求
    activityRewardReq     // 活动奖励请求
);

System.out.println("活动发布成功：" + resp.getSuccess());
```

## 📊 数据库表结构

```
coupon_kind (优惠券种类表)
    ↑
    | reward_id
    |
activity_reward (活动奖励表) ← 库存管理
    ↑
    | activity_id
    |
activity_config (活动配置表)
```

## 🏗️ 架构设计

```
Client Layer (DTO)
    ↓
App Layer (Service + Factory)
    ↓
Domain Layer (领域模型 + Repository接口)
    ↓
Infrastructure Layer (Repository实现 + Mapper + PO + Converter)
```

**设计模式**：
- ✅ 领域驱动设计（DDD）
- ✅ 工厂方法模式
- ✅ 分层架构
- ✅ Repository模式

## 🔑 核心类

| 类型 | 类名 | 说明 |
|-----|------|------|
| Service | `ActivityPublishService` | 活动发布服务接口 |
| ServiceImpl | `ActivityPublishServiceImpl` | 服务实现（核心业务逻辑） |
| Domain | `CouponKind` | 优惠券种类领域模型 |
| Domain | `ActivityConfig` | 活动配置领域模型 |
| Domain | `ActivityReward` | 活动奖励领域模型 |
| Factory | `CouponKindFactory` | 优惠券种类工厂 |
| Factory | `ActivityConfigFactory` | 活动配置工厂 |
| Factory | `ActivityRewardFactory` | 活动奖励工厂 |

## ✅ 项目状态

- ✅ 编译状态：BUILD SUCCESS
- ✅ Linter检查：No errors
- ✅ 单元测试：待补充
- ✅ 文档完整性：完整

## 📖 详细文档

请查看以下文档获取更多信息：

1. **[ACTIVITY_PUBLISH_GUIDE.md](ACTIVITY_PUBLISH_GUIDE.md)**
   - 完整的业务流程说明
   - 每个步骤的详细示例
   - SQL示例和数据表关系
   - 架构设计亮点

2. **[IMPLEMENTATION_SUMMARY.md](IMPLEMENTATION_SUMMARY.md)**
   - 所有新增类的详细说明
   - 技术实现细节
   - 代码统计和文件清单
   - 后续扩展建议

3. **[ActivityPublishExample.java](coupon-app/src/main/java/com/spotlight/coupon/app/example/ActivityPublishExample.java)**
   - 3个完整的可运行示例
   - 新用户活动、促销活动、节日活动

## 🎓 示例场景

### 场景1：新用户注册送券
- 优惠券：10元无门槛券
- 活动类型：新人活动
- 库存：50000张
- 规则：每人限领1张

### 场景2：双十一促销
- 优惠券：满100减20券
- 活动类型：促销活动
- 库存：100000张
- 规则：每人限领3张

### 场景3：春节红包雨
- 优惠券：随机金额红包
- 活动类型：节日活动
- 库存：1000000张
- 规则：每人限领10张，每天3次

## 🔧 技术栈

- **Spring Boot** - 应用框架
- **MyBatis** - 数据库操作
- **Lombok** - 简化代码
- **Maven** - 项目管理
- **Java 17** - 开发语言

## 📞 支持

如有问题，请参考详细文档或联系开发团队。

---

**Happy Coding! 🎉**

