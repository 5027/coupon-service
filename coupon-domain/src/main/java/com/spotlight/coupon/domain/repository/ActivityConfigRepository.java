package com.spotlight.coupon.domain.repository;

import com.spotlight.coupon.domain.model.ActivityConfig;

import java.util.List;

/**
 * 活动配置仓储接口
 *
 * @author spotlight
 */
public interface ActivityConfigRepository {

    /**
     * 根据ID查询活动配置
     *
     * @param activityConfigId 活动配置ID
     * @return 活动配置实体
     */
    ActivityConfig findById(Long activityConfigId);

    /**
     * 根据活动编码查询活动配置
     *
     * @param activityCode 活动编码
     * @return 活动配置实体
     */
    ActivityConfig findByActivityCode(String activityCode);

    /**
     * 保存活动配置
     *
     * @param activityConfig 活动配置实体
     * @return 保存后的活动配置（包含自动生成的ID）
     */
    ActivityConfig save(ActivityConfig activityConfig);

    /**
     * 更新活动配置
     *
     * @param activityConfig 活动配置实体
     * @return 更新是否成功
     */
    boolean update(ActivityConfig activityConfig);

    /**
     * 查询所有进行中的活动
     *
     * @return 活动配置列表
     */
    List<ActivityConfig> findRunningActivities();

    /**
     * 更新活动状态
     *
     * @param activityConfigId 活动配置ID
     * @param status           新状态
     * @return 更新是否成功
     */
    boolean updateStatus(Long activityConfigId, Integer status);
}

