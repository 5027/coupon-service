package com.spotlight.coupon.controller;

import com.spotlight.coupon.app.service.CouponService;
import com.spotlight.coupon.client.dto.CouponDTO;
import com.spotlight.coupon.client.request.CouponClaimReq;
import com.spotlight.coupon.client.response.CouponClaimResp;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 优惠券控制器
 *
 * @author yourcompany
 */
@Slf4j
@RestController
@RequestMapping("/api/coupon")
public class CouponController {

    @Resource
    private CouponService couponService;

    /**
     * 领取优惠券
     */
    @PostMapping("/claim")
    public CouponClaimResp claimCoupon(@RequestBody @Validated CouponClaimReq request) {
        log.info("领取优惠券接口调用, request={}", request);
        return couponService.claimCoupon(request);
    }

    /**
     * 查询用户优惠券列表
     */
    @GetMapping("/user/{userId}")
    public List<CouponDTO> getUserCoupons(@PathVariable Long userId) {
        log.info("查询用户优惠券列表, userId={}", userId);
        return couponService.getUserCoupons(userId);
    }

    /**
     * 使用优惠券
     */
    @PostMapping("/use")
    public Boolean useCoupon(@RequestParam Long couponId, @RequestParam Long orderId) {
        log.info("使用优惠券, couponId={}, orderId={}", couponId, orderId);
        return couponService.useCoupon(couponId, orderId);
    }
}

