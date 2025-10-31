package com.spotlight.coupon.infrastructure.persistence.impl;

import com.spotlight.coupon.domain.model.Coupon;
import com.spotlight.coupon.domain.repository.CouponRepository;
import com.spotlight.coupon.infrastructure.persistence.mapper.CouponMapper;
import com.spotlight.coupon.infrastructure.persistence.po.CouponCustomerPO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Repository;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 优惠券仓储实现
 *
 * @author spotlight
 */
@Repository
public class CouponRepositoryImpl implements CouponRepository {

    @Resource
    private CouponMapper couponMapper;

    @Override
    public Coupon findById(Long couponId) {
        CouponCustomerPO po = couponMapper.selectById(couponId);
        return po != null ? poToEntity(po) : null;
    }

    @Override
    public Coupon findByCouponCode(String couponCode) {
        CouponCustomerPO po = couponMapper.selectByCouponCode(couponCode);
        return po != null ? poToEntity(po) : null;
    }

    @Override
    public Coupon save(Coupon coupon) {
        CouponCustomerPO po = entityToPO(coupon);
        po.setCreateTime(LocalDateTime.now());
        po.setUpdateTime(LocalDateTime.now());
        couponMapper.insert(po);
        coupon.setId(po.getId());
        return coupon;
    }

    @Override
    public boolean update(Coupon coupon) {
        CouponCustomerPO po = entityToPO(coupon);
        po.setUpdateTime(LocalDateTime.now());
        return couponMapper.update(po) > 0;
    }

    @Override
    public List<Coupon> findByUserId(Long userId) {
        List<CouponCustomerPO> poList = couponMapper.selectByUserId(userId);
        return poList.stream()
                .map(this::poToEntity)
                .collect(Collectors.toList());
    }

    @Override
    public int countUserCouponsByActivity(Long userId, Long activityId) {
        // Note: The table structure changed - now uses coupon_kind_id instead of activity_id
        // This method needs to be refactored or deprecated
        throw new UnsupportedOperationException("Method needs refactoring for new table structure");
    }

    @Override
    public int batchExpireCoupons() {
        return couponMapper.batchExpireCoupons();
    }

    /**
     * PO 转 Entity
     */
    private Coupon poToEntity(CouponCustomerPO po) {
        Coupon entity = new Coupon();
        BeanUtils.copyProperties(po, entity);
        return entity;
    }

    /**
     * Entity 转 PO
     */
    private CouponCustomerPO entityToPO(Coupon entity) {
        CouponCustomerPO po = new CouponCustomerPO();
        BeanUtils.copyProperties(entity, po);
        return po;
    }
}

