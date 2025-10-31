package com.spotlight.coupon.app.handler;

import cn.hutool.core.util.IdUtil;
import com.spotlight.coupon.client.facade.ActivityRequest;
import com.spotlight.coupon.client.facade.ActivityResponse;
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
public class PromotionIActivityHandler implements IActivityHandler<ActivityRequest, ActivityResponse> {

    private static final Integer ACTIVITY_TYPE = 2; // 促销活动

    @Resource
    private CouponRepository couponRepository;

    @Resource
    private ActivityRepository activityRepository;

    @Resource
    private ApplicationEventPublisher eventPublisher;


    /**
     * 执行活动处理的核心方法。
     * 这是所有 Handler 对外暴露的唯一业务执行入口。
     *
     * @param request 具体的活动请求对象
     * @return 具体的活动响应对象
     */
    @Override
    public ActivityResponse execute(ActivityRequest request) {
        return null;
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

