package com.spotlight.coupon.client.response;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 优惠券种类响应
 *
 * @author spotlight
 */
@Data
public class CouponKindResp implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 优惠券种类ID
     */
    private Long couponKindId;

    /**
     * 优惠券名称
     */
    private String name;

    /**
     * 优惠券类型：1-代金券, 2-满减券, 3-折扣券
     */
    private Integer couponType;

    /**
     * 券面额（单位：分）
     */
    private Long price;

    /**
     * 使用规则（JSON格式）
     */
    private String rules;

    /**
     * 生效时长（单位：毫秒）
     */
    private Long effectTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}

