package com.spotlight.coupon.app.context;

import com.spotlight.coupon.client.facade.ActivityRequest;
import com.spotlight.coupon.client.facade.ActivityResponse;
import com.spotlight.coupon.client.request.ActivityParticipateReq;
import com.spotlight.coupon.domain.model.Activity;
import com.spotlight.coupon.domain.model.Coupon;
import com.spotlight.coupon.domain.model.User;
import lombok.Data;

// ActivityContext.java (Fact POJO)
@Data
public class ActivityContext {
    // --- 输入：从请求和数据库中准备 ---
    private ActivityRequest request; // 保留原始请求
    private User user;                      // 当前用户信息
    private Activity activity;                  // 当前活动信息
    private int userClaimedCount;             // 用户已领取数量

    // --- 输出：由规则引擎和业务逻辑填充 ---
    private boolean isAllowed = true;       // 规则校验结果，默认为 true
    private String failureCode;             // 失败代码
    private String failureReason;           // 失败原因
    private Coupon newCoupon;               // 成功后新生成的优惠券
}