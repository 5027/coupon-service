package com.spotlight.coupon.client.response;

import lombok.Data;

import java.io.Serializable;

/**
 * 活动发布响应
 *
 * @author spotlight
 */
@Data
public class ActivityPublishResp implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 活动配置ID
     */
    private Long activityConfigId;

    /**
     * 活动编码
     */
    private String activityCode;

    /**
     * 活动标题
     */
    private String activityTitle;

    /**
     * 活动状态：1-待发布, 2-进行中, 3-已结束, 4-已暂停
     */
    private Integer status;

    /**
     * 是否发布成功
     */
    private Boolean success;

    /**
     * 消息
     */
    private String message;
}

