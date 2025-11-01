package com.spotlight.coupon.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 活动奖励库存表持久化对象
 * 对应DDL表: activity_reward
 *
 * @author spotlight
 */
@Data
@TableName("activity_reward")
public class ActivityRewardPO {

    /**
     * 主键ID
     */
    @TableId(value = "activity_reward_id", type = IdType.AUTO)
    private Long activityRewardId;

    /**
     * 活动ID
     */
    @TableField("activity_id")
    private Long activityId;

    /**
     * 奖励ID（根据reward_type关联不同表）
     */
    @TableField("reward_id")
    private Long rewardId;

    /**
     * 奖励类型：1-优惠券, 2-积分, 3-实物
     */
    @TableField("reward_type")
    private Integer rewardType;

    /**
     * 总库存
     */
    @TableField("stock_total")
    private Integer stockTotal;

    /**
     * 剩余库存
     */
    @TableField("stock_remain")
    private Integer stockRemain;

    /**
     * 发放规则（JSON格式）
     */
    @TableField("rule")
    private String rule;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField("update_time")
    private LocalDateTime updateTime;
}

