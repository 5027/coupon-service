package com.spotlight.coupon.app.service;

import com.spotlight.coupon.client.request.ActivityConfigCreateReq;
import com.spotlight.coupon.client.request.ActivityPublishReq;
import com.spotlight.coupon.client.request.ActivityRewardCreateReq;
import com.spotlight.coupon.client.request.CouponKindCreateReq;
import com.spotlight.coupon.client.response.ActivityPublishResp;
import com.spotlight.coupon.client.response.CouponKindResp;

/**
 * 活动发布服务接口
 * 实现后台运营人员配置活动的完整流程
 *
 * @author spotlight
 */
public interface ActivityPublishService {

    /**
     * 第1步：创建优惠券种类
     * 运营人员定义优惠券模板，例如"10元无门槛券"
     *
     * @param request 优惠券种类创建请求
     * @return 创建后的优惠券种类（包含生成的ID）
     */
    CouponKindResp createCouponKind(CouponKindCreateReq request);

    /**
     * 第2步：创建活动配置
     * 创建一个活动，例如"新用户注册即送券"活动
     *
     * @param request 活动配置创建请求
     * @return 创建后的活动配置ID
     */
    Long createActivityConfig(ActivityConfigCreateReq request);

    /**
     * 第3步：关联活动与奖励并设置库存
     * 将优惠券模板关联到活动，并设置总库存和发放规则
     *
     * @param request 活动奖励创建请求
     * @return 创建后的活动奖励ID
     */
    Long createActivityReward(ActivityRewardCreateReq request);

    /**
     * 第4步：发布活动
     * 运营人员确认配置无误后，将活动状态从"待发布"改为"进行中"
     *
     * @param request 活动发布请求
     * @return 发布结果
     */
    ActivityPublishResp publishActivity(ActivityPublishReq request);

    /**
     * 一站式创建并发布活动
     * 完整执行步骤1-4的组合操作
     *
     * @param couponKindReq      优惠券种类创建请求
     * @param activityConfigReq  活动配置创建请求
     * @param activityRewardReq  活动奖励创建请求（不包含activityId，会自动填充）
     * @return 发布结果
     */
    ActivityPublishResp createAndPublishActivity(
            CouponKindCreateReq couponKindReq,
            ActivityConfigCreateReq activityConfigReq,
            ActivityRewardCreateReq activityRewardReq);
}

