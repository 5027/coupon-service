package com.spotlight.coupon.app.handler;

import com.spotlight.coupon.app.component.RuleEngineComponent;
import com.spotlight.coupon.app.context.ActivityContext;
import com.spotlight.coupon.client.exceptions.BusinessException;
import com.spotlight.coupon.client.request.ActivityParticipateReq;
import com.spotlight.coupon.client.response.ActivityParticipateResp;
import com.spotlight.coupon.domain.model.Activity;
import com.spotlight.coupon.domain.model.User;
import com.spotlight.coupon.domain.repository.ActivityRepository;
import com.spotlight.coupon.domain.repository.CouponRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

// --- in coupon-app/handler/NewUserActivityHandler.java ---
@Component("NEW_USER_ACTIVITYHandler") // Bean 的名字要和工厂里的约定一致
@RequiredArgsConstructor
@Slf4j
public class NewUserActivityHandler extends AbstractActivityHandler<ActivityParticipateReq, ActivityParticipateResp> {


    private final ActivityRepository activityRepository;
    private final RuleEngineComponent ruleEngine;
    private final CouponRepository couponRepository;
    @Override
    protected ActivityContext prepareContext(ActivityParticipateReq request) {
        Activity activity = activityRepository.findByActivityCode(request.getActivityCode());
        // 4.组装并返回上下文对象
        ActivityContext context = new ActivityContext();
        User user = new User();
        user.setUserId("1066");
        context.setActivity(activity);
        context.setUser(user);
        return context;
    }

    @Override
    protected void customCheck(ActivityContext context) {
        ruleEngine.execute("NEW_USER_RULES", context, kieSession -> {
            kieSession.setGlobal("now", LocalDateTime.now());
        });
            // 如果有其他全局变量，也可以在这里设置
            // kieSess
        // 检查规则执行结果
            if (!context.isAllowed()) {
                // 如果规则校验失败，直接抛出业务异常，中断流程
                throw new BusinessException(context.getFailureCode(), context.getFailureReason());

        }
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