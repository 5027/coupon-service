package com.spotlight.coupon.domain.model;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 优惠券领域实体
 *
 * @author yourcompany
 */
@Data
public class Coupon {

    /**
     * 优惠券ID
     */
    private Long id;

    /**
     * 优惠券码
     */
    private String couponCode;

    /**
     * 优惠券名称
     */
    private String couponName;

    /**
     * 优惠券类型：1-满减券, 2-折扣券, 3-代金券
     */
    private Integer couponType;

    /**
     * 折扣金额/折扣率
     */
    private BigDecimal discountAmount;

    /**
     * 使用门槛
     */
    private BigDecimal thresholdAmount;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 活动ID
     */
    private Long activityId;

    /**
     * 状态：0-未使用, 1-已使用, 2-已过期
     */
    private Integer status;

    /**
     * 领取时间
     */
    private LocalDateTime claimTime;

    /**
     * 使用时间
     */
    private LocalDateTime useTime;

    /**
     * 过期时间
     */
    private LocalDateTime expireTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    // 状态常量
    public static final int STATUS_UNUSED = 0;
    public static final int STATUS_USED = 1;
    public static final int STATUS_EXPIRED = 2;

    /**
     * 判断优惠券是否可用
     */
    public boolean isAvailable() {
        LocalDateTime now = LocalDateTime.now();
        return status == STATUS_UNUSED && 
               expireTime != null && 
               now.isBefore(expireTime);
    }

    /**
     * 判断是否满足使用门槛
     */
    public boolean meetsThreshold(BigDecimal orderAmount) {
        if (thresholdAmount == null) {
            return true;
        }
        return orderAmount.compareTo(thresholdAmount) >= 0;
    }

    /**
     * 使用优惠券
     */
    public void use(Long orderId) {
        if (!isAvailable()) {
            throw new IllegalStateException("优惠券不可用");
        }
        this.status = STATUS_USED;
        this.useTime = LocalDateTime.now();
    }

    /**
     * 过期优惠券
     */
    public void expire() {
        if (status == STATUS_UNUSED) {
            this.status = STATUS_EXPIRED;
        }
    }
}

