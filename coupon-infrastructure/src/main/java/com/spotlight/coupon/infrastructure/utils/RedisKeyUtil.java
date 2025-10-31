package com.spotlight.coupon.infrastructure.utils;

/**
 * Redis Key 工具类
 *
 * @author yourcompany
 */
public class RedisKeyUtil {

    /**
     * 优惠券前缀
     */
    private static final String COUPON_PREFIX = "coupon:";

    /**
     * 活动库存前缀
     */
    private static final String ACTIVITY_STOCK_PREFIX = "activity:stock:";

    /**
     * 用户领取次数前缀
     */
    private static final String USER_CLAIM_COUNT_PREFIX = "user:claim:";

    /**
     * 分布式锁前缀
     */
    private static final String LOCK_PREFIX = "lock:";

    /**
     * 获取优惠券 Key
     */
    public static String getCouponKey(Long couponId) {
        return COUPON_PREFIX + couponId;
    }

    /**
     * 获取活动库存 Key
     */
    public static String getActivityStockKey(Long activityId) {
        return ACTIVITY_STOCK_PREFIX + activityId;
    }

    /**
     * 获取用户领取次数 Key
     */
    public static String getUserClaimCountKey(Long userId, Long activityId) {
        return USER_CLAIM_COUNT_PREFIX + userId + ":" + activityId;
    }

    /**
     * 获取分布式锁 Key
     */
    public static String getLockKey(String bizKey) {
        return LOCK_PREFIX + bizKey;
    }
}

