package com.spotlight.coupon.infrastructure.persistence.mapper;

import com.spotlight.coupon.infrastructure.persistence.po.ActivityConfigPO;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 活动配置 Mapper
 *
 * @author spotlight
 */
@Mapper
public interface ActivityMapper {
    ActivityConfigPO selectByActivityCode(@Param("activityCode") String activityCode);
    /**
     * 根据ID查询
     */
    @Select("SELECT * FROM activity_config WHERE id = #{id} AND deleted = 0")
    ActivityConfigPO selectById(@Param("id") Long id);

    /**
     * 插入活动配置
     */
    @Insert("INSERT INTO activity_config (activity_name, activity_desc, status, start_time, end_time, " +
            "activity_rule, create_time, update_time, creator, updater, deleted) " +
            "VALUES (#{activityName}, #{activityDesc}, #{status}, #{startTime}, #{endTime}, " +
            "#{activityRule}, #{createTime}, #{updateTime}, #{creator}, #{updater}, 0)")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(ActivityConfigPO activityConfigPO);

    /**
     * 更新活动配置
     */
    @Update("UPDATE activity_config SET activity_name = #{activityName}, activity_desc = #{activityDesc}, " +
            "status = #{status}, start_time = #{startTime}, end_time = #{endTime}, " +
            "activity_rule = #{activityRule}, update_time = #{updateTime}, updater = #{updater} " +
            "WHERE id = #{id} AND deleted = 0")
    int update(ActivityConfigPO activityConfigPO);

    /**
     * 查询进行中的活动列表
     */
    @Select("SELECT * FROM activity_config WHERE status = 1 AND deleted = 0 " +
            "AND start_time <= NOW() AND end_time >= NOW() ORDER BY create_time DESC")
    List<ActivityConfigPO> selectActiveActivities();
}

