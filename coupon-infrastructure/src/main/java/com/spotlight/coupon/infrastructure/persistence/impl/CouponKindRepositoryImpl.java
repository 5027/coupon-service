package com.spotlight.coupon.infrastructure.persistence.impl;

import com.spotlight.coupon.domain.model.CouponKind;
import com.spotlight.coupon.domain.repository.CouponKindRepository;
import com.spotlight.coupon.infrastructure.persistence.mapper.CouponKindMapper;
import com.spotlight.coupon.infrastructure.persistence.po.CouponKindPO;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;

/**
 * 优惠券种类仓储实现
 *
 * @author spotlight
 */
@Repository
public class CouponKindRepositoryImpl implements CouponKindRepository {

    @Resource
    private CouponKindMapper couponKindMapper;

    @Override
    public CouponKind findById(Long couponKindId) {
        CouponKindPO po = couponKindMapper.selectById(couponKindId);
        return po != null ? poToDomain(po) : null;
    }

    @Override
    public CouponKind save(CouponKind couponKind) {
        CouponKindPO po = domainToPO(couponKind);
        po.setCreateTime(LocalDateTime.now());
        po.setUpdateTime(LocalDateTime.now());
        couponKindMapper.insert(po); // MyBatis-Plus 自动处理主键回填
        couponKind.setCouponKindId(po.getCouponKindId());
        return couponKind;
    }

    @Override
    public boolean update(CouponKind couponKind) {
        CouponKindPO po = domainToPO(couponKind);
        po.setUpdateTime(LocalDateTime.now());
        return couponKindMapper.updateById(po) > 0; // MyBatis-Plus 方法
    }

    @Override
    public boolean delete(Long couponKindId) {
        return couponKindMapper.deleteById(couponKindId) > 0; // MyBatis-Plus 方法
    }

    /**
     * PO 转 Domain
     */
    private CouponKind poToDomain(CouponKindPO po) {
        CouponKind domain = new CouponKind();
        BeanUtils.copyProperties(po, domain);
        return domain;
    }

    /**
     * Domain 转 PO
     */
    private CouponKindPO domainToPO(CouponKind domain) {
        CouponKindPO po = new CouponKindPO();
        BeanUtils.copyProperties(domain, po);
        return po;
    }
}
