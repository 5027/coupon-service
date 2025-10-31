package com.spotlight.coupon.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 活动参与记录表持久化对象
 *
 * @author spotlight
 */
@Data
@TableName("activity_record")
public class ActivityRecordPO {

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.INPUT)
    private Long id;

    /**
     * 活动ID
     */
    @TableField("activity_id")
    private Long activityId;

    /**
     * 用户ID
     */
    @TableField("user_id")
    private Long userId;

    /**
     * 奖励ID
     */
    @TableField("reward_id")
    private Long rewardId;

    /**
     * 参与时间
     */
    @TableField("participate_time")
    private LocalDateTime participateTime;

    /**
     * 参与渠道
     */
    @TableField("channel_code")
    private String channelCode;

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

    /**
     * 是否删除 0:否 1:是
     */
    @TableField("deleted")
    private Integer deleted;
}

