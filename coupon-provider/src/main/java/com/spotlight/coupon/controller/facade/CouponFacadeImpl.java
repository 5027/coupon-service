package com.spotlight.coupon.controller.facade;

import com.spotlight.coupon.app.service.CouponService;
import com.spotlight.coupon.client.dto.CouponDTO;
import com.spotlight.coupon.client.facade.CouponFacade;
import com.spotlight.coupon.client.request.CouponClaimReq;
import com.spotlight.coupon.client.response.CouponClaimResp;
import lombok.extern.slf4j.Slf4j;
import org.apache.dubbo.config.annotation.DubboService;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 优惠券 Dubbo Facade 实现
 *
 * @author yourcompany
 */
@Slf4j
@DubboService(version = "1.0.0", timeout = 3000)
public class CouponFacadeImpl implements CouponFacade {

    @Resource
    private CouponService couponService;

    @Override
    public CouponClaimResp claimCoupon(CouponClaimReq request) {
        log.info("Dubbo 领取优惠券调用, request={}", request);
        return couponService.claimCoupon(request);
    }

    @Override
    public List<CouponDTO> getUserCoupons(Long userId) {
        log.info("Dubbo 查询用户优惠券列表, userId={}", userId);
        return couponService.getUserCoupons(userId);
    }

    @Override
    public Boolean useCoupon(Long couponId, Long orderId) {
        log.info("Dubbo 使用优惠券, couponId={}, orderId={}", couponId, orderId);
        return couponService.useCoupon(couponId, orderId);
    }
}

