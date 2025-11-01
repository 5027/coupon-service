package com.spotlight.coupon.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.spotlight.coupon.infrastructure.persistence.po.CouponKindPO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 优惠券种类Mapper
 *
 * @author spotlight
 */
@Mapper
public interface CouponKindMapper extends BaseMapper<CouponKindPO> {
    // MyBatis-Plus 已提供基础的 CRUD 方法：insert, selectById, updateById, deleteById 等
}
