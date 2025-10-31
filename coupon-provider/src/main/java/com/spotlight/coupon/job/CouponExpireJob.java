package com.spotlight.coupon.job;

import com.spotlight.coupon.domain.repository.CouponRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import jakarta.annotation.Resource;

/**
 * 优惠券过期定时任务
 *
 * @author yourcompany
 */
@Slf4j
@Component
public class CouponExpireJob {

    @Resource
    private CouponRepository couponRepository;

    /**
     * 每小时执行一次过期优惠券处理
     */
    @Scheduled(cron = "0 0 * * * ?")
    public void expireCoupons() {
        log.info("开始执行优惠券过期任务");
        try {
            int count = couponRepository.batchExpireCoupons();
            log.info("优惠券过期任务执行完成, 过期数量: {}", count);
        } catch (Exception e) {
            log.error("优惠券过期任务执行失败", e);
        }
    }
}

