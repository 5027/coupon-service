package com.spotlight.coupon.client.request;

import lombok.Data;

import java.io.Serializable;

/**
 * 创建活动配置请求
 *
 * @author spotlight
 */
@Data
public class ActivityConfigCreateReq implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 活动编码（业务唯一标识）
     */
    private String activityCode;

    /**
     * 活动标题
     */
    private String activityTitle;

    /**
     * 活动类型：1-新人活动, 2-促销活动, 3-节日活动
     */
    private Integer activityType;

    /**
     * 活动开始时间（时间戳）
     */
    private Long startTime;

    /**
     * 活动结束时间（时间戳）
     */
    private Long endTime;
}

