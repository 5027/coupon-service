package com.spotlight.coupon.client.request;

import com.spotlight.coupon.client.facade.ActivityRequest;
import lombok.Data;

@Data
public class ActivityParticipateReq implements ActivityRequest {
    private String userId;
    private String activityCode;
}