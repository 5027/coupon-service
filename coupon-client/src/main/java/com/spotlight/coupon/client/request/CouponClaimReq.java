package com.spotlight.coupon.client.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;

/**
 * 优惠券领取请求
 *
 * @author yourcompany
 */
@Data
public class CouponClaimReq implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    /**
     * 活动ID
     */
    @NotNull(message = "活动ID不能为空")
    private Long activityId;

    /**
     * 渠道来源
     */
    @NotBlank(message = "渠道来源不能为空")
    private String channel;
}

