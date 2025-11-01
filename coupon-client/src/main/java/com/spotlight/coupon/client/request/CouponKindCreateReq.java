package com.spotlight.coupon.client.request;

import lombok.Data;

import java.io.Serializable;

/**
 * 创建优惠券种类请求
 *
 * @author spotlight
 */
@Data
public class CouponKindCreateReq implements Serializable {

    private static final long serialVersionUID = 1L;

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
     * 例如: {"min_spend": 0, "max_discount": 10000}
     */
    private String rules;

    /**
     * 生效时长（单位：毫秒）
     * 从领取时间开始计算
     */
    private Long effectTime;
}

