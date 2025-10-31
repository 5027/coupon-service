package com.spotlight.coupon.domain.model;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 活动领域实体
 *
 * @author yourcompany
 */
@Data
public class Activity {

    /**
     * 活动ID
     */
    private Long id;

    /**
     * 活动名称
     */
    private String activityName;

    /**
     * 活动类型：1-新人活动, 2-促销活动, 3-节日活动
     */
    private Integer activityType;

    /**
     * 活动状态：0-未开始, 1-进行中, 2-已结束
     */
    private Integer status;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 总库存
     */
    private Integer totalStock;

    /**
     * 剩余库存
     */
    private Integer remainStock;

    /**
     * 每人限领数量
     */
    private Integer limitPerUser;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 判断活动是否进行中
     */
    public boolean isActive() {
        LocalDateTime now = LocalDateTime.now();
        return status == 1 && now.isAfter(startTime) && now.isBefore(endTime);
    }

    /**
     * 判断是否有库存
     */
    public boolean hasStock() {
        return remainStock != null && remainStock > 0;
    }

    /**
     * 扣减库存
     */
    public boolean decreaseStock(int quantity) {
        if (remainStock == null || remainStock < quantity) {
            return false;
        }
        remainStock -= quantity;
        return true;
    }
}

