package com.spotlight.coupon.infrastructure.persistence.mapper;

import com.spotlight.coupon.infrastructure.persistence.po.CouponCustomerPO;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 用户优惠券 Mapper
 *
 * @author spotlight
 */
@Mapper
public interface CouponMapper {

    /**
     * 根据ID查询
     */
    @Select("SELECT * FROM coupon_customer WHERE id = #{id} AND deleted = 0")
    CouponCustomerPO selectById(@Param("id") Long id);

    /**
     * 根据优惠券码查询
     */
    @Select("SELECT * FROM coupon_customer WHERE coupon_code = #{couponCode} AND deleted = 0")
    CouponCustomerPO selectByCouponCode(@Param("couponCode") String couponCode);

    /**
     * 插入用户优惠券
     */
    @Insert("INSERT INTO coupon_customer (user_id, coupon_kind_id, coupon_code, status, " +
            "receive_time, expire_time, create_time, update_time, deleted) " +
            "VALUES (#{userId}, #{couponKindId}, #{couponCode}, #{status}, " +
            "#{receiveTime}, #{expireTime}, #{createTime}, #{updateTime}, 0)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(CouponCustomerPO couponCustomerPO);

    /**
     * 更新用户优惠券
     */
    @Update("UPDATE coupon_customer SET status = #{status}, use_time = #{useTime}, " +
            "update_time = #{updateTime} WHERE id = #{id} AND deleted = 0")
    int update(CouponCustomerPO couponCustomerPO);

    /**
     * 查询用户优惠券列表
     */
    @Select("SELECT * FROM coupon_customer WHERE user_id = #{userId} AND deleted = 0 ORDER BY create_time DESC")
    List<CouponCustomerPO> selectByUserId(@Param("userId") Long userId);

    /**
     * 统计用户某模板已领取的优惠券数量
     */
    @Select("SELECT COUNT(*) FROM coupon_customer WHERE user_id = #{userId} AND coupon_kind_id = #{couponKindId} AND deleted = 0")
    int countUserCouponsByKind(@Param("userId") Long userId, @Param("couponKindId") Long couponKindId);

    /**
     * 批量过期优惠券
     */
    @Update("UPDATE coupon_customer SET status = 2, update_time = NOW() " +
            "WHERE status = 0 AND expire_time < NOW() AND deleted = 0")
    int batchExpireCoupons();
}

