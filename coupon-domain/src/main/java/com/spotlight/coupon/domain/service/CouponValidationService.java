package com.spotlight.coupon.domain.service;

import com.spotlight.coupon.domain.model.Activity;
import com.spotlight.coupon.domain.model.Coupon;

import java.math.BigDecimal;

/**
 * 优惠券验证领域服务
 *
 * @author yourcompany
 */
public interface CouponValidationService {

    /**
     * 验证活动是否可以领取
     *
     * @param activity 活动实体
     * @return 验证结果消息
     */
    String validateActivityForClaim(Activity activity);

    /**
     * 验证用户是否可以领取优惠券
     *
     * @param userId         用户ID
     * @param activity       活动实体
     * @param userClaimCount 用户已领取数量
     * @return 验证结果消息
     */
    String validateUserClaimLimit(Long userId, Activity activity, int userClaimCount);

    /**
     * 验证优惠券是否可以使用
     *
     * @param coupon      优惠券
     * @param orderAmount 订单金额
     * @return 验证结果消息
     */
    String validateCouponForUse(Coupon coupon, BigDecimal orderAmount);
}

