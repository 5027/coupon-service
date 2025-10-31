package com.spotlight.coupon.client.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 优惠券领取响应
 *
 * @author yourcompany
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CouponClaimResp implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 优惠券ID
     */
    private Long couponId;

    /**
     * 优惠券码
     */
    private String couponCode;

    /**
     * 是否领取成功
     */
    private Boolean success;

    /**
     * 消息
     */
    private String message;
}

