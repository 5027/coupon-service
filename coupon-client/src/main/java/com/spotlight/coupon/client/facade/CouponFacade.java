package com.spotlight.coupon.client.facade;

import com.spotlight.coupon.client.request.CouponClaimReq;
import com.spotlight.coupon.client.response.CouponClaimResp;
import com.spotlight.coupon.client.dto.CouponDTO;

import java.util.List;

/**
 * 优惠券 Dubbo Facade 接口
 * 对外暴露的 RPC 接口
 *
 * @author yourcompany
 */
public interface CouponFacade {

    /**
     * 领取优惠券
     *
     * @param request 领取请求
     * @return 领取响应
     */
    CouponClaimResp claimCoupon(CouponClaimReq request);

    /**
     * 查询用户优惠券列表
     *
     * @param userId 用户ID
     * @return 优惠券列表
     */
    List<CouponDTO> getUserCoupons(Long userId);

    /**
     * 使用优惠券
     *
     * @param couponId 优惠券ID
     * @param orderId  订单ID
     * @return 是否使用成功
     */
    Boolean useCoupon(Long couponId, Long orderId);
}

