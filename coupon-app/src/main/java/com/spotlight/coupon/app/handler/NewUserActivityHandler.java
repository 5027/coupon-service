package com.spotlight.coupon.app.handler;

import com.spotlight.coupon.app.component.RuleEngineComponent;
import com.spotlight.coupon.app.context.ActivityContext;
import com.spotlight.coupon.client.request.ActivityParticipateReq;
import com.spotlight.coupon.client.request.ActivityParticipateResp;
import com.spotlight.coupon.client.request.CouponClaimReq;
import com.spotlight.coupon.domain.model.Activity;
import com.spotlight.coupon.domain.model.Coupon;
import com.spotlight.coupon.domain.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

// --- in coupon-app/handler/NewUserActivityHandler.java ---
@Component("NEW_USER_ACTIVITYHandler") // Bean 的名字要和工厂里的约定一致
@RequiredArgsConstructor
@Slf4j
public class NewUserActivityHandler extends AbstractActivityHandler<ActivityParticipateReq, ActivityParticipateResp> {


    private final ActivityRepository activityRepository;
    private final RuleEngineComponent ruleEngine;
    @Override
    protected ActivityContext prepareContext(ActivityParticipateReq request) {
        return null;
    }

    @Override
    protected void customCheck(ActivityContext context) {

        ruleEngine.execute("NEW_USER_RULES", context);
    }

    @Override
    protected void doBiz(ActivityContext context) {

    }

    @Override
    protected ActivityParticipateResp buildResponse(ActivityContext context) {
        return null;
    }

    /**
     * 获取支持的活动类型
     *
     * @return 活动类型
     */
    @Override
    public Integer getSupportedActivityType() {
        return 0;
    }
}