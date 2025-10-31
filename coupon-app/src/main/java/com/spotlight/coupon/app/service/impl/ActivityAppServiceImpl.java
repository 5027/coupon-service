package com.spotlight.coupon.app.service.impl;

import com.spotlight.coupon.app.factory.ActivityHandlerFactory;
import com.spotlight.coupon.app.handler.IActivityHandler;
import com.spotlight.coupon.client.facade.ActivityRequest;
import com.spotlight.coupon.client.facade.ActivityResponse;
import com.spotlight.coupon.client.request.ActivityParticipateReq;
import com.spotlight.coupon.client.request.ActivityParticipateResp;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
@Slf4j
public class ActivityAppServiceImpl {
    private ActivityHandlerFactory handlerFactory;

    public ActivityResponse participate(ActivityParticipateReq request) {
        String activityCode = request.getActivityCode();
        String activityType = resolveActivityType(activityCode);
        log.debug("解析出的活动类型为: {}", activityType);

        // 3. 使用工厂，根据活动类型获取对应的 Handler (具体策略)
        //    这里的 handler 就是 NewUserActivityHandler 的实例
        IActivityHandler<ActivityRequest, ActivityResponse> handler = handlerFactory.getHandler(activityType);

        log.debug("找到活动处理器: {}", handler.getClass().getSimpleName());

        // 4. 执行 Handler 的核心方法，并返回结果
        //    这里会触发 NewUserActivityHandler 里的 execute 模板方法
        return handler.execute(request);

    }

    private String resolveActivityType(String activityCode) {
        // 伪代码：实际可以查库或根据编码规则解析
        if (activityCode.startsWith("NEW_USER")) {
            return "NEW_USER_ACTIVITY";
        }
        return "DEFAULT_ACTIVITY";
    }
}
