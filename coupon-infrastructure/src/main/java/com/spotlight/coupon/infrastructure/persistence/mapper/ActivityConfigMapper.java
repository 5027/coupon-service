package com.spotlight.coupon.infrastructure.persistence.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.spotlight.coupon.infrastructure.persistence.po.ActivityConfigPO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 活动配置Mapper
 *
 * @author spotlight
 */
@Mapper
public interface ActivityConfigMapper extends BaseMapper<ActivityConfigPO> {
    
    /**
     * 根据活动编码查询（业务查询，保留自定义SQL）
     */
    @Select("SELECT * FROM activity_config WHERE activity_code = #{activityCode}")
    ActivityConfigPO selectByActivityCode(@Param("activityCode") String activityCode);
    
    /**
     * 查询进行中的活动（业务查询，保留自定义SQL）
     */
    @Select("SELECT * FROM activity_config WHERE status = 2")
    List<ActivityConfigPO> selectRunningActivities();
}
