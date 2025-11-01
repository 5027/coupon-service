package com.spotlight.coupon.infrastructure.persistence.impl;

import com.spotlight.coupon.domain.model.ActivityConfig;
import com.spotlight.coupon.domain.repository.ActivityConfigRepository;
import com.spotlight.coupon.infrastructure.persistence.mapper.ActivityConfigMapper;
import com.spotlight.coupon.infrastructure.persistence.po.ActivityConfigPO;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 活动配置仓储实现
 *
 * @author spotlight
 */
@Repository
public class ActivityConfigRepositoryImpl implements ActivityConfigRepository {

    @Resource
    private ActivityConfigMapper activityConfigMapper;

    @Override
    public ActivityConfig findById(Long activityConfigId) {
        ActivityConfigPO po = activityConfigMapper.selectById(activityConfigId);
        return po != null ? poToDomain(po) : null;
    }

    @Override
    public ActivityConfig findByActivityCode(String activityCode) {
        ActivityConfigPO po = activityConfigMapper.selectByActivityCode(activityCode);
        return po != null ? poToDomain(po) : null;
    }

    @Override
    public ActivityConfig save(ActivityConfig activityConfig) {
        ActivityConfigPO po = domainToPO(activityConfig);
        po.setCreateTime(LocalDateTime.now());
        po.setUpdateTime(LocalDateTime.now());
        activityConfigMapper.insert(po); // MyBatis-Plus 自动处理主键回填
        activityConfig.setActivityConfigId(po.getActivityConfigId());
        return activityConfig;
    }

    @Override
    public boolean update(ActivityConfig activityConfig) {
        ActivityConfigPO po = domainToPO(activityConfig);
        po.setUpdateTime(LocalDateTime.now());
        return activityConfigMapper.updateById(po) > 0; // MyBatis-Plus 方法
    }

    @Override
    public List<ActivityConfig> findRunningActivities() {
        List<ActivityConfigPO> poList = activityConfigMapper.selectRunningActivities();
        return poList.stream()
                .map(this::poToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean updateStatus(Long activityConfigId, Integer status) {
        ActivityConfigPO po = new ActivityConfigPO();
        po.setActivityConfigId(activityConfigId);
        po.setStatus(status);
        po.setUpdateTime(LocalDateTime.now());
        return activityConfigMapper.updateById(po) > 0; // MyBatis-Plus 方法
    }

    /**
     * PO 转 Domain
     */
    private ActivityConfig poToDomain(ActivityConfigPO po) {
        ActivityConfig domain = new ActivityConfig();
        BeanUtils.copyProperties(po, domain);
        return domain;
    }

    /**
     * Domain 转 PO
     */
    private ActivityConfigPO domainToPO(ActivityConfig domain) {
        ActivityConfigPO po = new ActivityConfigPO();
        BeanUtils.copyProperties(domain, po);
        return po;
    }
}
