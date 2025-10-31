package com.spotlight.coupon.domain.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 优惠券领取事件
 *
 * @author yourcompany
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CouponClaimedEvent {

    /**
     * 事件ID
     */
    private String eventId;

    /**
     * 优惠券ID
     */
    private Long couponId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 活动ID
     */
    private Long activityId;

    /**
     * 渠道来源
     */
    private String channel;

    /**
     * 事件时间
     */
    private LocalDateTime eventTime;

    public CouponClaimedEvent(Long couponId, Long userId, Long activityId, String channel) {
        this.eventId = java.util.UUID.randomUUID().toString();
        this.couponId = couponId;
        this.userId = userId;
        this.activityId = activityId;
        this.channel = channel;
        this.eventTime = LocalDateTime.now();
    }
}

