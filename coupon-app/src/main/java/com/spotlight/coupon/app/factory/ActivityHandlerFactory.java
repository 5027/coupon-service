package com.spotlight.coupon.app.factory;

import com.spotlight.coupon.app.handler.IActivityHandler;
import com.spotlight.coupon.client.facade.ActivityRequest;
import com.spotlight.coupon.client.facade.ActivityResponse;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 活动处理器工厂
 *
 * @author yourcompany
 */
@Component
public class ActivityHandlerFactory {

    @Resource
    private List<IActivityHandler<ActivityRequest, ActivityResponse>> handlers;

    private Map<Integer, IActivityHandler<ActivityRequest, ActivityResponse>> handlerMap = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        for (IActivityHandler<ActivityRequest, ActivityResponse> handler : handlers) {
            handlerMap.put(handler.getSupportedActivityType(), handler);
        }
    }

    /**
     * 根据活动类型获取处理器
     *
     * @param activityType 活动类型
     * @return 活动处理器
     */
    public IActivityHandler<ActivityRequest, ActivityResponse> getHandler(String activityType) {
        return handlerMap.get(activityType);
    }
}

