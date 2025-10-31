package com.spotlight.coupon.app.handler;

import com.spotlight.coupon.client.request.CouponClaimReq;
import com.spotlight.coupon.domain.model.Activity;
import com.spotlight.coupon.domain.model.Coupon;

/**
 * 活动处理器接口 - 策略模式
 *
 * @author yourcompany
 */
public interface ActivityHandler {

    /**
     * 处理优惠券领取
     *
     * @param request  领取请求
     * @param activity 活动实体
     * @return 优惠券实体
     */
    Coupon handle(CouponClaimReq request, Activity activity);

    /**
     * 获取支持的活动类型
     *
     * @return 活动类型
     */
    Integer getSupportedActivityType();
}

