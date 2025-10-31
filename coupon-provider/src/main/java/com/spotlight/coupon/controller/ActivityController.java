package com.spotlight.coupon.controller;

import com.spotlight.coupon.app.service.ActivityAppService;
import com.spotlight.coupon.app.service.ActivityService;
import com.spotlight.coupon.client.request.ActivityParticipateReq;
import com.spotlight.coupon.client.response.ActivityParticipateResp;
import com.spotlight.coupon.domain.model.Activity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 活动控制器
 *
 * @author yourcompany
 */
@Slf4j
@RestController
@RequestMapping("/api/activity")
@RequiredArgsConstructor
public class ActivityController {

    @Resource
    private ActivityService activityService;
    private ActivityAppService activityAppService;
    /**
     * 根据ID查询活动
     */
    @GetMapping("/{activityId}")
    public Activity getActivityById(@PathVariable Long activityId) {
        log.info("查询活动详情, activityId={}", activityId);
        return activityService.getActivityById(activityId);
    }

    /**
     * 创建活动
     */
    @PostMapping("/create")
    public Activity createActivity(@RequestBody Activity activity) {
        log.info("创建活动, activity={}", activity);
        return activityService.createActivity(activity);
    }

    /**
     * 查询进行中的活动列表
     */
    @GetMapping("/active")
    public List<Activity> getActiveActivities() {
        log.info("查询进行中的活动列表");
        return activityService.getActiveActivities();
    }


    @PostMapping("/participate")
    public ActivityParticipateResp participate(@RequestBody ActivityParticipateReq request) {
        return (ActivityParticipateResp) activityAppService.participate(request);
    }
}

