package com.spotlight.coupon.domain.model;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 活动配置 - 领域实体
 * 对应数据表: activity_config
 *
 * @author spotlight
 */
@Data
public class ActivityConfig {

    /**
     * 活动配置ID
     */
    private Long activityConfigId;

    /**
     * 活动编码（业务唯一标识）
     */
    private String activityCode;

    /**
     * 活动标题
     */
    private String activityTitle;

    /**
     * 活动类型：1-新人活动, 2-促销活动, 3-节日活动
     */
    private Integer activityType;

    /**
     * 活动状态：1-待发布, 2-进行中, 3-已结束, 4-已暂停
     */
    private Integer status;

    /**
     * 活动开始时间（时间戳）
     */
    private Long startTime;

    /**
     * 活动结束时间（时间戳）
     */
    private Long endTime;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    // 状态常量
    public static final int STATUS_DRAFT = 1;      // 待发布
    public static final int STATUS_RUNNING = 2;    // 进行中
    public static final int STATUS_ENDED = 3;      // 已结束
    public static final int STATUS_PAUSED = 4;     // 已暂停

    // 活动类型常量
    public static final int TYPE_NEW_USER = 1;     // 新人活动
    public static final int TYPE_PROMOTION = 2;    // 促销活动
    public static final int TYPE_FESTIVAL = 3;     // 节日活动

    /**
     * 判断活动是否可以发布
     */
    public boolean canPublish() {
        return status == STATUS_DRAFT && isConfigValid();
    }

    /**
     * 判断活动是否进行中
     */
    public boolean isRunning() {
        if (status != STATUS_RUNNING) {
            return false;
        }
        long now = System.currentTimeMillis();
        return now >= startTime && now <= endTime;
    }

    /**
     * 判断活动配置是否有效
     */
    public boolean isConfigValid() {
        if (activityCode == null || activityCode.isEmpty()) {
            return false;
        }
        if (activityTitle == null || activityTitle.isEmpty()) {
            return false;
        }
        if (activityType == null || activityType < 1 || activityType > 3) {
            return false;
        }
        if (startTime == null || endTime == null || startTime >= endTime) {
            return false;
        }
        return true;
    }

    /**
     * 发布活动
     */
    public void publish() {
        if (!canPublish()) {
            throw new IllegalStateException("活动状态不允许发布或配置无效");
        }
        this.status = STATUS_RUNNING;
        this.updateTime = LocalDateTime.now();
    }

    /**
     * 暂停活动
     */
    public void pause() {
        if (status != STATUS_RUNNING) {
            throw new IllegalStateException("只有进行中的活动才能暂停");
        }
        this.status = STATUS_PAUSED;
        this.updateTime = LocalDateTime.now();
    }

    /**
     * 结束活动
     */
    public void end() {
        if (status != STATUS_RUNNING && status != STATUS_PAUSED) {
            throw new IllegalStateException("只有进行中或已暂停的活动才能结束");
        }
        this.status = STATUS_ENDED;
        this.updateTime = LocalDateTime.now();
    }
}

