package com.spotlight.coupon.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 活动奖励库存表持久化对象
 *
 * @author spotlight
 */
@Data
@TableName("activity_reward")
public class ActivityRewardPO {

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
     * 优惠券模板ID
     */
    @TableField("coupon_kind_id")
    private Long couponKindId;

    /**
     * 奖励总库存
     */
    @TableField("total_stock")
    private Integer totalStock;

    /**
     * 剩余库存
     */
    @TableField("remain_stock")
    private Integer remainStock;

    /**
     * 每人限领数量
     */
    @TableField("limit_per_user")
    private Integer limitPerUser;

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
     * 创建人
     */
    @TableField("creator")
    private String creator;

    /**
     * 更新人
     */
    @TableField("updater")
    private String updater;

    /**
     * 是否删除 0:否 1:是
     */
    @TableField("deleted")
    private Integer deleted;
}

