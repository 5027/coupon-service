package com.spotlight.coupon.infrastructure.persistence.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.spotlight.coupon.domain.model.Activity;
import com.spotlight.coupon.domain.repository.ActivityRepository;
import com.spotlight.coupon.infrastructure.persistence.mapper.ActivityMapper;
import com.spotlight.coupon.infrastructure.persistence.po.ActivityConfigPO;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Repository;

import jakarta.annotation.Resource;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 活动仓储实现
 *
 * @author spotlight
 */
@Repository
public class ActivityRepositoryImpl implements ActivityRepository {

    @Resource
    private ActivityMapper activityMapper;

    @Override
    public Activity findById(Long activityId) {
        ActivityConfigPO po = activityMapper.selectById(activityId);
        return po != null ? poToEntity(po) : null;
    }
    @Override
    public Activity findByActivityCode(String activityCode) {
        // 使用 MyBatis-Plus 的 QueryWrapper 来构建查询条件

        // selectOne 会根据查询条件返回一条记录，如果结果超过一条会报错
        ActivityConfigPO po = activityMapper.selectByActivityCode(activityCode);

        // 如果找到了记录，就转换成领域对象并返回
        return po != null ? poToEntity(po) : null;
    }
    @Override
    public Activity save(Activity activity) {
        ActivityConfigPO po = entityToPO(activity);
        po.setCreateTime(LocalDateTime.now());
        po.setUpdateTime(LocalDateTime.now());
        activityMapper.insert(po);
        activity.setId(po.getActivityConfigId());
        return activity;
    }

    @Override
    public boolean update(Activity activity) {
        ActivityConfigPO po = entityToPO(activity);
        po.setUpdateTime(LocalDateTime.now());
        return activityMapper.update(po) > 0;
    }

    @Override
    public List<Activity> findActiveActivities() {
        List<ActivityConfigPO> poList = activityMapper.selectActiveActivities();
        return poList.stream()
                .map(this::poToEntity)
                .collect(Collectors.toList());
    }

    @Override
    public boolean decreaseStock(Long activityId, Integer quantity) {
        // Note: decreaseStock is no longer applicable to activity_config table
        // Stock management should be handled in activity_reward table
        throw new UnsupportedOperationException("Stock management should use ActivityRewardRepository");
    }

    /**
     * PO 转 Entity
     */
    private Activity poToEntity(ActivityConfigPO po) {
        Activity entity = new Activity();
        BeanUtils.copyProperties(po, entity);
        return entity;
    }

    /**
     * Entity 转 PO
     */
    private ActivityConfigPO entityToPO(Activity entity) {
        ActivityConfigPO po = new ActivityConfigPO();
        BeanUtils.copyProperties(entity, po);
        return po;
    }
}

