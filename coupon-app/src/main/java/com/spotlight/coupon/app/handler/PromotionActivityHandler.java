package com.spotlight.coupon.app.handler;

import cn.hutool.core.util.IdUtil;
import com.spotlight.coupon.client.request.CouponClaimReq;
import com.spotlight.coupon.domain.event.CouponClaimedEvent;
import com.spotlight.coupon.domain.model.Activity;
import com.spotlight.coupon.domain.model.Coupon;
import com.spotlight.coupon.domain.repository.ActivityRepository;
import com.spotlight.coupon.domain.repository.CouponRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 促销活动处理器
 *
 * @author yourcompany
 */
@Slf4j
@Component
public class PromotionActivityHandler implements ActivityHandler {

    private static final Integer ACTIVITY_TYPE = 2; // 促销活动

    @Resource
    private CouponRepository couponRepository;

    @Resource
    private ActivityRepository activityRepository;

    @Resource
    private ApplicationEventPublisher eventPublisher;

    @Override
    public Coupon handle(CouponClaimReq request, Activity activity) {
        // 1. 验证活动状态
        if (!activity.isActive()) {
            throw new RuntimeException("活动未开始或已结束");
        }

        // 2. 验证库存
        if (!activity.hasStock()) {
            throw new RuntimeException("优惠券已抢完");
        }

        // 3. 验证用户领取次数
        int userClaimCount = couponRepository.countUserCouponsByActivity(
                request.getUserId(), request.getActivityId());
        if (userClaimCount >= activity.getLimitPerUser()) {
            throw new RuntimeException("已达到领取上限");
        }

        // 4. 扣减库存
        boolean decreased = activityRepository.decreaseStock(activity.getId(), 1);
        if (!decreased) {
            throw new RuntimeException("库存扣减失败");
        }

        // 5. 创建优惠券
        Coupon coupon = createCoupon(request, activity);
        couponRepository.save(coupon);

        // 6. 发布领取事件
        CouponClaimedEvent event = new CouponClaimedEvent(
                coupon.getId(), request.getUserId(), 
                request.getActivityId(), request.getChannel());
        eventPublisher.publishEvent(event);

        log.info("促销优惠券领取成功, couponId={}, userId={}", coupon.getId(), request.getUserId());
        return coupon;
    }

    @Override
    public Integer getSupportedActivityType() {
        return ACTIVITY_TYPE;
    }

    /**
     * 创建优惠券
     */
    private Coupon createCoupon(CouponClaimReq request, Activity activity) {
        Coupon coupon = new Coupon();
        coupon.setCouponCode(generateCouponCode());
        coupon.setCouponName(activity.getActivityName() + "-促销券");
        coupon.setCouponType(2); // 折扣券
        coupon.setDiscountAmount(new BigDecimal("0.85")); // 8.5折
        coupon.setThresholdAmount(new BigDecimal("100.00"));
        coupon.setUserId(request.getUserId());
        coupon.setActivityId(request.getActivityId());
        coupon.setStatus(Coupon.STATUS_UNUSED);
        coupon.setClaimTime(LocalDateTime.now());
        coupon.setExpireTime(LocalDateTime.now().plusDays(7));
        return coupon;
    }

    /**
     * 生成优惠券码
     */
    private String generateCouponCode() {
        return "PM" + IdUtil.getSnowflakeNextIdStr();
    }
}

