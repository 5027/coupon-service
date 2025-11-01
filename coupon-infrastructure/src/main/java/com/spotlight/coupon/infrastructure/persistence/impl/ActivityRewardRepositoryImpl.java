package com.spotlight.coupon.infrastructure.persistence.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.spotlight.coupon.domain.model.ActivityReward;
import com.spotlight.coupon.domain.repository.ActivityRewardRepository;
import com.spotlight.coupon.infrastructure.persistence.mapper.ActivityRewardMapper;
import com.spotlight.coupon.infrastructure.persistence.po.ActivityRewardPO;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 活动奖励仓储实现
 *
 * @author spotlight
 */
@Repository
public class ActivityRewardRepositoryImpl implements ActivityRewardRepository {

    @Resource
    private ActivityRewardMapper activityRewardMapper;

    @Override
    public ActivityReward findById(Long activityRewardId) {
        ActivityRewardPO po = activityRewardMapper.selectById(activityRewardId);
        return po != null ? poToDomain(po) : null;
    }

    @Override
    public List<ActivityReward> findByActivityId(Long activityId) {
        LambdaQueryWrapper<ActivityRewardPO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ActivityRewardPO::getActivityId, activityId);
        List<ActivityRewardPO> poList = activityRewardMapper.selectList(queryWrapper);
        return poList.stream()
                .map(this::poToDomain)
                .collect(Collectors.toList());
    }

    @Override
    public ActivityReward save(ActivityReward activityReward) {
        ActivityRewardPO po = domainToPO(activityReward);
        po.setCreateTime(LocalDateTime.now());
        po.setUpdateTime(LocalDateTime.now());
        activityRewardMapper.insert(po); // MyBatis-Plus 自动处理主键回填
        activityReward.setActivityRewardId(po.getActivityRewardId());
        return activityReward;
    }

    @Override
    public boolean update(ActivityReward activityReward) {
        ActivityRewardPO po = domainToPO(activityReward);
        po.setUpdateTime(LocalDateTime.now());
        return activityRewardMapper.updateById(po) > 0; // MyBatis-Plus 方法
    }

    @Override
    public boolean decreaseStock(Long activityRewardId, Integer quantity) {
        return activityRewardMapper.decreaseStock(activityRewardId, quantity) > 0;
    }

    @Override
    public boolean increaseStock(Long activityRewardId, Integer quantity) {
        return activityRewardMapper.increaseStock(activityRewardId, quantity) > 0;
    }

    /**
     * PO 转 Domain
     */
    private ActivityReward poToDomain(ActivityRewardPO po) {
        ActivityReward domain = new ActivityReward();
        BeanUtils.copyProperties(po, domain);
        return domain;
    }

    /**
     * Domain 转 PO
     */
    private ActivityRewardPO domainToPO(ActivityReward domain) {
        ActivityRewardPO po = new ActivityRewardPO();
        BeanUtils.copyProperties(domain, po);
        return po;
    }
}
