package com.spotlight.coupon.app.service.impl;

import com.spotlight.coupon.app.service.ActivityService;
import com.spotlight.coupon.domain.model.Activity;
import com.spotlight.coupon.domain.repository.ActivityRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 活动应用服务实现
 *
 * @author yourcompany
 */
@Slf4j
@Service
public class ActivityServiceImpl implements ActivityService {

    @Resource
    private ActivityRepository activityRepository;

    @Override
    public Activity getActivityById(Long activityId) {
        return activityRepository.findById(activityId);
    }

    @Override
    public Activity createActivity(Activity activity) {
        return activityRepository.save(activity);
    }

    @Override
    public List<Activity> getActiveActivities() {
        return activityRepository.findActiveActivities();
    }
}

