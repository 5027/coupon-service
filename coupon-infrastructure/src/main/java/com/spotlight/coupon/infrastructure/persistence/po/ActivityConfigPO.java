package com.spotlight.coupon.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 活动配置表持久化对象
 * 对应DDL表: activity_config
 *
 * @author spotlight
 */
@Data
@TableName("activity_config")
public class ActivityConfigPO {

    /**
     * 主键ID
     */
    @TableId(value = "activity_config_id", type = IdType.AUTO)
    private Long activityConfigId;

    /**
     * 活动编码（业务唯一标识）
     */
    @TableField("activity_code")
    private String activityCode;

    /**
     * 活动标题
     */
    @TableField("activity_title")
    private String activityTitle;

    /**
     * 活动类型：1-新人活动, 2-促销活动, 3-节日活动
     */
    @TableField("activity_type")
    private Integer activityType;

    /**
     * 活动状态：1-待发布, 2-进行中, 3-已结束, 4-已暂停
     */
    @TableField("status")
    private Integer status;

    /**
     * 活动开始时间（时间戳）
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 活动结束时间（时间戳）
     */
    @TableField("end_time")
    private LocalDateTime endTime;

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

