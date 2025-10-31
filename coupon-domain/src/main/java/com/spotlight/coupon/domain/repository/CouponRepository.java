package com.spotlight.coupon.domain.repository;

import com.spotlight.coupon.domain.model.Coupon;

import java.util.List;

/**
 * 优惠券仓储接口
 *
 * @author yourcompany
 */
public interface CouponRepository {

    /**
     * 根据ID查询优惠券
     *
     * @param couponId 优惠券ID
     * @return 优惠券实体
     */
    Coupon findById(Long couponId);

    /**
     * 根据优惠券码查询
     *
     * @param couponCode 优惠券码
     * @return 优惠券实体
     */
    Coupon findByCouponCode(String couponCode);

    /**
     * 保存优惠券
     *
     * @param coupon 优惠券实体
     * @return 保存后的优惠券
     */
    Coupon save(Coupon coupon);

    /**
     * 更新优惠券
     *
     * @param coupon 优惠券实体
     * @return 更新是否成功
     */
    boolean update(Coupon coupon);

    /**
     * 查询用户优惠券列表
     *
     * @param userId 用户ID
     * @return 优惠券列表
     */
    List<Coupon> findByUserId(Long userId);

    /**
     * 统计用户在某活动下已领取的优惠券数量
     *
     * @param userId     用户ID
     * @param activityId 活动ID
     * @return 已领取数量
     */
    int countUserCouponsByActivity(Long userId, Long activityId);

    /**
     * 批量过期优惠券
     *
     * @return 更新数量
     */
    int batchExpireCoupons();
}

