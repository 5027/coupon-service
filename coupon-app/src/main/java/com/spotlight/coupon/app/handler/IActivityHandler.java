package com.spotlight.coupon.app.handler;

import com.spotlight.coupon.client.facade.ActivityRequest;
import com.spotlight.coupon.client.facade.ActivityResponse;
import com.spotlight.coupon.client.request.CouponClaimReq;
import com.spotlight.coupon.domain.model.Activity;
import com.spotlight.coupon.domain.model.Coupon;

/**
 * 活动处理器接口 - 策略模式
 *
 * @author yourcompany
 */
public interface IActivityHandler<T extends ActivityRequest, R extends ActivityResponse> {


    /**
     * 执行活动处理的核心方法。
     * 这是所有 Handler 对外暴露的唯一业务执行入口。
     *
     * @param request 具体的活动请求对象
     * @return 具体的活动响应对象
     */
    R execute(T request);

    /**
     * 获取支持的活动类型
     *
     * @return 活动类型
     */
    Integer getSupportedActivityType();


}

