package com.spotlight.coupon.app.factory;

import com.spotlight.coupon.client.request.ActivityRewardCreateReq;
import com.spotlight.coupon.domain.model.ActivityReward;
import org.springframework.beans.BeanUtils;

/**
 * 活动奖励工厂
 * 负责领域模型、DTO之间的转换
 *
 * @author spotlight
 */
public class ActivityRewardFactory {

    /**
     * 从创建请求构建领域模型
     */
    public static ActivityReward createFromRequest(ActivityRewardCreateReq request) {
        if (request == null) {
            return null;
        }
        ActivityReward activityReward = new ActivityReward();
        BeanUtils.copyProperties(request, activityReward);
        // 初始化剩余库存 = 总库存
        activityReward.setStockRemain(request.getStockTotal());
        return activityReward;
    }
}
