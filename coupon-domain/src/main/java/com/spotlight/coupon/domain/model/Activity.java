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

    private Long id;
    private String activityName;
    private String activityType;
    private Integer status;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer totalStock;
    private Integer remainStock;
    private Integer limitPerUser;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    /**
     * 判断活动是否还未开始
     * @return true 如果当前时间在活动开始时间之前
     */
    public boolean isBeforeStart() {
        // 如果没有开始时间，则认为活动已开始（或状态无效）
        return startTime != null && LocalDateTime.now().isBefore(startTime);
    }

    /**
     * 判断活动是否已经结束
     * @return true 如果当前时间在活动结束时间之后
     */
    public boolean isAfterEnd() {
        // 如果没有结束时间，则认为活动永不结束
        return endTime != null && LocalDateTime.now().isAfter(endTime);
    }

    /**
     * 判断活动是否进行中
     * 这个方法同时检查了状态和时间，是更严格的业务判断。
     */
    public boolean isActive() {
        LocalDateTime now = LocalDateTime.now();
        // 确保状态为“进行中”，并且当前时间在有效期内
        return status != null && status == 1 &&
                startTime != null && now.isAfter(startTime) &&
                endTime != null && now.isBefore(endTime);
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
        if (!hasStock() || remainStock < quantity) {
            return false;
        }
        this.remainStock -= quantity;
        return true;
    }
}