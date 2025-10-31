package com.spotlight.coupon.app.service;

import com.spotlight.coupon.client.request.ActivityParticipateReq;
import com.spotlight.coupon.client.request.ActivityParticipateResp;

public interface ActivityAppService {
    public String resolveActivityType(String activityCode);
    public ActivityParticipateResp participate(ActivityParticipateReq request);
}
