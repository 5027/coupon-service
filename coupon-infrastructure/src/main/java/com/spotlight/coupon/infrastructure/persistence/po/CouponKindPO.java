package com.spotlight.coupon.infrastructure.persistence.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 优惠券模板表持久化对象
 * 对应DDL表: coupon_kind
 *
 * @author spotlight
 */
@Data
@TableName("coupon_kind")
public class CouponKindPO {

    /**
     * 主键ID
     */
    @TableId(value = "coupon_kind_id", type = IdType.AUTO)
    private Long couponKindId;

    /**
     * 优惠券名称
     */
    @TableField("name")
    private String name;

    /**
     * 优惠券类型 1:代金券 2:满减券 3:折扣券
     */
    @TableField("coupon_type")
    private Integer couponType;

    /**
     * 券面额（单位：分）
     */
    @TableField("price")
    private Long price;

    /**
     * 使用规则（JSON格式）
     */
    @TableField("rules")
    private String rules;

    /**
     * 生效时长（单位：毫秒）
     */
    @TableField("effect_time")
    private Long effectTime;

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

