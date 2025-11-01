package com.spotlight.coupon.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.spotlight.coupon.infrastructure.persistence.po.ActivityRewardPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

/**
 * 活动奖励Mapper
 *
 * @author spotlight
 */
@Mapper
public interface ActivityRewardMapper extends BaseMapper<ActivityRewardPO> {
    
    /**
     * 扣减库存（使用乐观锁，保留自定义SQL）
     */
    @Update("UPDATE activity_reward SET stock_remain = stock_remain - #{quantity}, update_time = NOW() " +
            "WHERE activity_reward_id = #{activityRewardId} AND stock_remain >= #{quantity}")
    int decreaseStock(@Param("activityRewardId") Long activityRewardId, @Param("quantity") Integer quantity);
    
    /**
     * 增加库存（保留自定义SQL）
     */
    @Update("UPDATE activity_reward SET stock_remain = stock_remain + #{quantity}, update_time = NOW() " +
            "WHERE activity_reward_id = #{activityRewardId}")
    int increaseStock(@Param("activityRewardId") Long activityRewardId, @Param("quantity") Integer quantity);
}
