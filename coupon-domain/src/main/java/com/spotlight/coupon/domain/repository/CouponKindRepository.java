package com.spotlight.coupon.domain.repository;

import com.spotlight.coupon.domain.model.CouponKind;

/**
 * 优惠券种类仓储接口
 *
 * @author spotlight
 */
public interface CouponKindRepository {

    /**
     * 根据ID查询优惠券种类
     *
     * @param couponKindId 优惠券种类ID
     * @return 优惠券种类实体
     */
    CouponKind findById(Long couponKindId);

    /**
     * 保存优惠券种类
     *
     * @param couponKind 优惠券种类实体
     * @return 保存后的优惠券种类（包含自动生成的ID）
     */
    CouponKind save(CouponKind couponKind);

    /**
     * 更新优惠券种类
     *
     * @param couponKind 优惠券种类实体
     * @return 更新是否成功
     */
    boolean update(CouponKind couponKind);

    /**
     * 删除优惠券种类
     *
     * @param couponKindId 优惠券种类ID
     * @return 删除是否成功
     */
    boolean delete(Long couponKindId);
}

