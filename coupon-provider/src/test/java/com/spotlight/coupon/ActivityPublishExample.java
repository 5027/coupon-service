package com.spotlight.coupon;



import com.spotlight.coupon.app.service.ActivityPublishService;
import com.spotlight.coupon.client.request.ActivityConfigCreateReq;
import com.spotlight.coupon.client.request.ActivityPublishReq;
import com.spotlight.coupon.client.request.ActivityRewardCreateReq;
import com.spotlight.coupon.client.request.CouponKindCreateReq;
import com.spotlight.coupon.client.response.ActivityPublishResp;
import com.spotlight.coupon.client.response.CouponKindResp;
import com.spotlight.coupon.domain.model.ActivityReward;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * 活动发布服务使用示例
 * 演示完整的后台配置阶段流程
 *
 * @author spotlight
 */
@Slf4j
@Component
@SpringBootTest
public class ActivityPublishExample {

    @Resource
    private ActivityPublishService activityPublishService;

    /**
     * 示例：分步创建并发布活动
     * 场景：新用户注册即送10元无门槛券
     */
    public void exampleStepByStep() {
        log.info("========== 开始分步创建并发布活动 ==========");

        // ===== 第1步：创建优惠券种类 =====
        log.info("第1步：创建优惠券种类");
        CouponKindCreateReq couponKindReq = new CouponKindCreateReq();
        couponKindReq.setName("新人专享10元无门槛券");
        couponKindReq.setCouponType(1);  // 1-代金券
        couponKindReq.setPrice(1000L);   // 1000分 = 10元
        couponKindReq.setRules("{\"min_spend\": 0}");  // 无门槛
        couponKindReq.setEffectTime(2592000000L);  // 30天有效（毫秒）

        CouponKindResp couponKindResp = activityPublishService.createCouponKind(couponKindReq);
        Long couponKindId = couponKindResp.getCouponKindId();
        log.info("第1步完成：创建优惠券种类成功，ID={}", couponKindId);

        // ===== 第2步：创建活动配置 =====
        log.info("第2步：创建活动配置");
        ActivityConfigCreateReq activityConfigReq = new ActivityConfigCreateReq();
        activityConfigReq.setActivityCode("NEW_USER_2024_Q4");  // 唯一业务编码
        activityConfigReq.setActivityTitle("2024年第四季度新人好礼活动");
        activityConfigReq.setActivityType(1);  // 1-新人活动

        // 设置活动时间：2023-11-01 到 2024-01-31
        activityConfigReq.setStartTime(1698768000000L);  // 2023-11-01 00:00:00
        activityConfigReq.setEndTime(1706544000000L);    // 2024-01-31 00:00:00

        Long activityConfigId = activityPublishService.createActivityConfig(activityConfigReq);
        log.info("第2步完成：创建活动配置成功，ID={}，状态=待发布", activityConfigId);

        // ===== 第3步：关联活动与奖励并设置库存 =====
        log.info("第3步：关联活动与奖励并设置库存");
        ActivityRewardCreateReq activityRewardReq = new ActivityRewardCreateReq();
        activityRewardReq.setActivityId(activityConfigId);  // 关联到活动
        activityRewardReq.setRewardId(couponKindId);        // 关联到优惠券模板
        activityRewardReq.setRewardType(ActivityReward.REWARD_TYPE_COUPON);  // 1-优惠券
        activityRewardReq.setStockTotal(50000);             // 总库存50000张
        activityRewardReq.setRule("{\"user_type\": \"NEW_USER\", \"limit_per_user\": 1}");

        Long activityRewardId = activityPublishService.createActivityReward(activityRewardReq);
        log.info("第3步完成：创建活动奖励成功，ID={}，总库存=50000，剩余库存=50000", activityRewardId);

        // ===== 第4步：发布活动 =====
        log.info("第4步：发布活动");
        ActivityPublishReq publishReq = new ActivityPublishReq();
        publishReq.setActivityConfigId(activityConfigId);
        publishReq.setOperatorId(1001L);  // 操作人ID
        publishReq.setRemark("运营人员张三发布");

        ActivityPublishResp publishResp = activityPublishService.publishActivity(publishReq);

        if (publishResp.getSuccess()) {
            log.info("第4步完成：活动发布成功！");
            log.info("  - 活动ID: {}", publishResp.getActivityConfigId());
            log.info("  - 活动编码: {}", publishResp.getActivityCode());
            log.info("  - 活动标题: {}", publishResp.getActivityTitle());
            log.info("  - 活动状态: {} (2-进行中)", publishResp.getStatus());
        } else {
            log.error("活动发布失败：{}", publishResp.getMessage());
        }

        log.info("========== 分步创建并发布活动完成 ==========");
    }

    /**
     * 示例：一站式创建并发布活动
     * 场景：促销活动 - 满100减20
     */
    @Test
    public void exampleOneStop() {
        log.info("========== 开始一站式创建并发布活动 ==========");

        // 准备优惠券种类请求
        CouponKindCreateReq couponKindReq = new CouponKindCreateReq();
        couponKindReq.setName("双十一专享满100减20券");
        couponKindReq.setCouponType(2);  // 2-满减券
        couponKindReq.setPrice(2000L);   // 20元
        couponKindReq.setRules("{\"min_spend\": 10000}");  // 满100元
        couponKindReq.setEffectTime(604800000L);  // 7天有效

        // 准备活动配置请求
        ActivityConfigCreateReq activityConfigReq = new ActivityConfigCreateReq();
        activityConfigReq.setActivityCode("DOUBLE_ELEVEN_2024");
        activityConfigReq.setActivityTitle("双十一购物狂欢节");
        activityConfigReq.setActivityType(2);  // 2-促销活动
        activityConfigReq.setStartTime(1699632000000L);  // 2023-11-11 00:00:00
        activityConfigReq.setEndTime(1699718400000L);    // 2023-11-12 00:00:00

        // 准备活动奖励请求
        ActivityRewardCreateReq activityRewardReq = new ActivityRewardCreateReq();
        activityRewardReq.setStockTotal(100000);  // 10万张券
        activityRewardReq.setRule("{\"user_type\": \"ALL\", \"limit_per_user\": 3}");

        // 一键创建并发布
        ActivityPublishResp publishResp = activityPublishService.createAndPublishActivity(
                couponKindReq,
                activityConfigReq,
                activityRewardReq
        );

        if (publishResp.getSuccess()) {
            log.info("一站式创建并发布活动成功！");
            log.info("  - 活动ID: {}", publishResp.getActivityConfigId());
            log.info("  - 活动编码: {}", publishResp.getActivityCode());
            log.info("  - 活动标题: {}", publishResp.getActivityTitle());
            log.info("  - 发布状态: 成功");
        } else {
            log.error("一站式创建并发布活动失败：{}", publishResp.getMessage());
        }

        log.info("========== 一站式创建并发布活动完成 ==========");
    }

    /**
     * 示例：节日活动 - 春节红包雨
     */
    public void exampleFestivalActivity() {
        log.info("========== 创建节日活动：春节红包雨 ==========");

        // 优惠券种类：随机金额红包
        CouponKindCreateReq couponKindReq = new CouponKindCreateReq();
        couponKindReq.setName("春节红包");
        couponKindReq.setCouponType(1);  // 代金券
        couponKindReq.setPrice(500L);    // 5元（实际金额可能是随机的）
        couponKindReq.setRules("{\"min_spend\": 0, \"random_amount\": true}");
        couponKindReq.setEffectTime(1296000000L);  // 15天有效

        // 活动配置：春节期间
        ActivityConfigCreateReq activityConfigReq = new ActivityConfigCreateReq();
        activityConfigReq.setActivityCode("SPRING_FESTIVAL_2025");
        activityConfigReq.setActivityTitle("2025春节红包雨活动");
        activityConfigReq.setActivityType(3);  // 3-节日活动
        activityConfigReq.setStartTime(1706544000000L);  // 2024-01-30 00:00:00
        activityConfigReq.setEndTime(1707062400000L);    // 2024-02-05 00:00:00

        // 活动奖励：大量库存
        ActivityRewardCreateReq activityRewardReq = new ActivityRewardCreateReq();
        activityRewardReq.setStockTotal(1000000);  // 100万张红包
        activityRewardReq.setRule("{\"user_type\": \"ALL\", \"limit_per_user\": 10, \"time_limit\": \"每天3次\"}");

        // 一键创建并发布
        ActivityPublishResp publishResp = activityPublishService.createAndPublishActivity(
                couponKindReq,
                activityConfigReq,
                activityRewardReq
        );

        if (publishResp.getSuccess()) {
            log.info("春节红包雨活动创建并发布成功！");
            log.info("  - 活动编码: {}", publishResp.getActivityCode());
            log.info("  - 红包总数: 1000000 张");
        }

        log.info("========== 节日活动创建完成 ==========");
    }
}

