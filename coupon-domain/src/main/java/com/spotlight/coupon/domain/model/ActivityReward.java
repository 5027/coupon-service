package com.spotlight.coupon.domain.model;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 活动奖励 - 领域实体
 * 对应数据表: activity_reward
 * 关联活动与优惠券模板，并管理库存
 *
 * @author spotlight
 */
@Data
public class ActivityReward {

    /**
     * 活动奖励ID
     */
    private Long activityRewardId;

    /**
     * 活动ID（关联activity_config）
     */
    private Long activityId;

    /**
     * 奖励ID（根据reward_type关联不同表，如coupon_kind）
     */
    private Long rewardId;

    /**
     * 奖励类型：1-优惠券, 2-积分, 3-实物
     */
    private Integer rewardType;

    /**
     * 总库存
     */
    private Integer stockTotal;

    /**
     * 剩余库存
     */
    private Integer stockRemain;

    /**
     * 发放规则（JSON格式）
     * 例如: {"user_type": "NEW_USER", "limit_per_user": 1}
     */
    private String rule;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    // 奖励类型常量
    public static final int REWARD_TYPE_COUPON = 1;   // 优惠券
    public static final int REWARD_TYPE_POINTS = 2;   // 积分
    public static final int REWARD_TYPE_GOODS = 3;    // 实物

    /**
     * 判断是否有库存
     */
    public boolean hasStock() {
        return stockRemain != null && stockRemain > 0;
    }

    /**
     * 判断库存是否充足
     */
    public boolean hasStock(int quantity) {
        return stockRemain != null && stockRemain >= quantity;
    }

    /**
     * 扣减库存
     *
     * @param quantity 扣减数量
     * @return 是否扣减成功
     */
    public boolean decreaseStock(int quantity) {
        if (!hasStock(quantity)) {
            return false;
        }
        this.stockRemain -= quantity;
        this.updateTime = LocalDateTime.now();
        return true;
    }

    /**
     * 增加库存（用于库存回滚）
     *
     * @param quantity 增加数量
     */
    public void increaseStock(int quantity) {
        if (this.stockRemain == null) {
            this.stockRemain = 0;
        }
        this.stockRemain += quantity;
        this.updateTime = LocalDateTime.now();
    }

    /**
     * 验证配置是否有效
     */
    public boolean isValid() {
        return activityId != null
                && rewardId != null
                && rewardType != null && (rewardType >= 1 && rewardType <= 3)
                && stockTotal != null && stockTotal > 0
                && stockRemain != null && stockRemain >= 0
                && stockRemain <= stockTotal;
    }
}

