package com.spotlight.coupon.domain.repository;

import com.spotlight.coupon.domain.model.Activity;

import java.util.List;

/**
 * 活动仓储接口
 *
 * @author yourcompany
 */
public interface ActivityRepository {

    /**
     * 根据ID查询活动
     *
     * @param activityId 活动ID
     * @return 活动实体
     */
    Activity findById(Long activityId);

    Activity findByActivityCode(String activityCode);

    /**
     * 保存活动
     *
     * @param activity 活动实体
     * @return 保存后的活动
     */
    Activity save(Activity activity);

    /**
     * 更新活动
     *
     * @param activity 活动实体
     * @return 更新是否成功
     */
    boolean update(Activity activity);

    /**
     * 查询进行中的活动列表
     *
     * @return 活动列表
     */
    List<Activity> findActiveActivities();

    /**
     * 扣减活动库存
     *
     * @param activityId 活动ID
     * @param quantity   扣减数量
     * @return 扣减是否成功
     */
    boolean decreaseStock(Long activityId, Integer quantity);
}

