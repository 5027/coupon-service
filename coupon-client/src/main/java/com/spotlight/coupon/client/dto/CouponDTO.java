package com.spotlight.coupon.client.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 优惠券数据传输对象
 *
 * @author yourcompany
 */
@Data
public class CouponDTO implements Serializable {

    private static final long serialVersionUID = 1L;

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
}

