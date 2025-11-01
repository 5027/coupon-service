package com.spotlight.coupon.app.factory;

import com.spotlight.coupon.client.request.ActivityConfigCreateReq;
import com.spotlight.coupon.domain.model.ActivityConfig;
import org.springframework.beans.BeanUtils;

/**
 * 活动配置工厂
 * 负责领域模型、DTO之间的转换
 *
 * @author spotlight
 */
public class ActivityConfigFactory {

    /**
     * 从创建请求构建领域模型
     */
    public static ActivityConfig createFromRequest(ActivityConfigCreateReq request) {
        if (request == null) {
            return null;
        }
        ActivityConfig activityConfig = new ActivityConfig();
        BeanUtils.copyProperties(request, activityConfig);
        // 新创建的活动状态默认为"待发布"
        activityConfig.setStatus(1);
        return activityConfig;
    }
}
