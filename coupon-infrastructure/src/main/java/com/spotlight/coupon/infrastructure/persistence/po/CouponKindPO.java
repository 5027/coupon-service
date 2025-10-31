package com.spotlight.coupon.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 优惠券模板表持久化对象
 *
 * @author spotlight
 */
@Data
@TableName("coupon_kind")
public class CouponKindPO {

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.INPUT)
    private Long id;

    /**
     * 优惠券名称
     */
    @TableField("coupon_name")
    private String couponName;

    /**
     * 优惠券类型 1:满减券 2:折扣券 3:代金券
     */
    @TableField("coupon_type")
    private Integer couponType;

    /**
     * 折扣金额/折扣率
     */
    @TableField("discount_amount")
    private BigDecimal discountAmount;

    /**
     * 使用门槛金额
     */
    @TableField("threshold_amount")
    private BigDecimal thresholdAmount;

    /**
     * 有效期类型 1:固定时间 2:领取后N天
     */
    @TableField("valid_type")
    private Integer validType;

    /**
     * 有效天数
     */
    @TableField("valid_days")
    private Integer validDays;

    /**
     * 固定开始时间
     */
    @TableField("valid_start_time")
    private LocalDateTime validStartTime;

    /**
     * 固定结束时间
     */
    @TableField("valid_end_time")
    private LocalDateTime validEndTime;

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

