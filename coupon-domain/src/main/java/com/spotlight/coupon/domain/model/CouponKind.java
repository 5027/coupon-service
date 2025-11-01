package com.spotlight.coupon.domain.model;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 优惠券种类/模板 - 领域实体
 * 对应数据表: coupon_kind
 *
 * @author spotlight
 */
@Data
public class CouponKind {

    /**
     * 优惠券种类ID
     */
    private Long couponKindId;

    /**
     * 优惠券名称
     */
    private String name;

    /**
     * 优惠券类型：1-代金券, 2-满减券, 3-折扣券
     */
    private Integer couponType;

    /**
     * 券面额（单位：分）
     */
    private Long price;

    /**
     * 使用规则（JSON格式）
     * 例如: {"min_spend": 0, "max_discount": 10000}
     */
    private String rules;

    /**
     * 生效时长（单位：毫秒）
     * 从领取时间开始计算
     */
    private Long effectTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    // 状态常量
    public static final int TYPE_CASH = 1;       // 代金券
    public static final int TYPE_REDUCTION = 2;  // 满减券
    public static final int TYPE_DISCOUNT = 3;   // 折扣券

    /**
     * 判断是否为无门槛券
     */
    public boolean isNoThreshold() {
        return rules != null && rules.contains("\"min_spend\":0") 
               || rules.contains("\"min_spend\": 0");
    }

    /**
     * 验证优惠券种类配置是否有效
     */
    public boolean isValid() {
        return name != null && !name.isEmpty()
                && couponType != null && (couponType >= 1 && couponType <= 3)
                && price != null && price > 0
                && effectTime != null && effectTime > 0;
    }
}

