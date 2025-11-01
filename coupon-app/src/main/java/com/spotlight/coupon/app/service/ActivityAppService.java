package com.spotlight.coupon.app.service;

import com.spotlight.coupon.client.facade.ActivityResponse;
import com.spotlight.coupon.client.request.ActivityParticipateReq;

public interface ActivityAppService {
    public String resolveActivityType(String activityCode);
    public ActivityResponse participate(ActivityParticipateReq request);
}
