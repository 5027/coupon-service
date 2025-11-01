package com.spotlight.coupon.client.request;

import lombok.Data;

import java.io.Serializable;

/**
 * 创建活动奖励请求
 *
 * @author spotlight
 */
@Data
public class ActivityRewardCreateReq implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 活动ID（关联activity_config）
     */
    private Long activityId;

    /**
     * 奖励ID（根据reward_type关联不同表，如coupon_kind）
     */
    private Long rewardId;

    /**
     * 奖励类型：1-优惠券, 2-积分, 3-实物
     */
    private Integer rewardType;

    /**
     * 总库存
     */
    private Integer stockTotal;

    /**
     * 发放规则（JSON格式）
     * 例如: {"user_type": "NEW_USER", "limit_per_user": 1}
     */
    private String rule;
}

