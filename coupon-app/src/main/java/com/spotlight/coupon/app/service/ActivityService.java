package com.spotlight.coupon.app.service;

import com.spotlight.coupon.domain.model.Activity;

import java.util.List;

/**
 * 活动应用服务接口
 *
 * @author yourcompany
 */
public interface ActivityService {

    /**
     * 根据ID查询活动
     *
     * @param activityId 活动ID
     * @return 活动实体
     */
    Activity getActivityById(Long activityId);

    /**
     * 创建活动
     *
     * @param activity 活动实体
     * @return 创建后的活动
     */
    Activity createActivity(Activity activity);

    /**
     * 查询进行中的活动列表
     *
     * @return 活动列表
     */
    List<Activity> getActiveActivities();
}

