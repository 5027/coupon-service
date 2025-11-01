package com.spotlight.coupon.domain.repository;

import com.spotlight.coupon.domain.model.ActivityReward;

import java.util.List;

/**
 * 活动奖励仓储接口
 *
 * @author spotlight
 */
public interface ActivityRewardRepository {

    /**
     * 根据ID查询活动奖励
     *
     * @param activityRewardId 活动奖励ID
     * @return 活动奖励实体
     */
    ActivityReward findById(Long activityRewardId);

    /**
     * 根据活动ID查询所有奖励
     *
     * @param activityId 活动ID
     * @return 活动奖励列表
     */
    List<ActivityReward> findByActivityId(Long activityId);

    /**
     * 保存活动奖励
     *
     * @param activityReward 活动奖励实体
     * @return 保存后的活动奖励（包含自动生成的ID）
     */
    ActivityReward save(ActivityReward activityReward);

    /**
     * 更新活动奖励
     *
     * @param activityReward 活动奖励实体
     * @return 更新是否成功
     */
    boolean update(ActivityReward activityReward);

    /**
     * 扣减库存（使用乐观锁）
     *
     * @param activityRewardId 活动奖励ID
     * @param quantity         扣减数量
     * @return 扣减是否成功
     */
    boolean decreaseStock(Long activityRewardId, Integer quantity);

    /**
     * 增加库存（用于库存回滚）
     *
     * @param activityRewardId 活动奖励ID
     * @param quantity         增加数量
     * @return 增加是否成功
     */
    boolean increaseStock(Long activityRewardId, Integer quantity);
}

