package com.spotlight.coupon.client.request;

import lombok.Data;

import java.io.Serializable;

/**
 * 活动发布请求
 *
 * @author spotlight
 */
@Data
public class ActivityPublishReq implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 活动配置ID
     */
    private Long activityConfigId;

    /**
     * 操作人ID
     */
    private Long operatorId;

    /**
     * 操作备注
     */
    private String remark;
}

