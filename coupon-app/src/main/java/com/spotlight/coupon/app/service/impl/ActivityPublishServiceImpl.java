package com.spotlight.coupon.app.service.impl;

import com.spotlight.coupon.app.factory.ActivityConfigFactory;
import com.spotlight.coupon.app.factory.ActivityRewardFactory;
import com.spotlight.coupon.app.factory.CouponKindFactory;
import com.spotlight.coupon.app.service.ActivityPublishService;
import com.spotlight.coupon.client.request.ActivityConfigCreateReq;
import com.spotlight.coupon.client.request.ActivityPublishReq;
import com.spotlight.coupon.client.request.ActivityRewardCreateReq;
import com.spotlight.coupon.client.request.CouponKindCreateReq;
import com.spotlight.coupon.client.response.ActivityPublishResp;
import com.spotlight.coupon.client.response.CouponKindResp;
import com.spotlight.coupon.domain.model.ActivityConfig;
import com.spotlight.coupon.domain.model.ActivityReward;
import com.spotlight.coupon.domain.model.CouponKind;
import com.spotlight.coupon.domain.repository.ActivityConfigRepository;
import com.spotlight.coupon.domain.repository.ActivityRewardRepository;
import com.spotlight.coupon.domain.repository.CouponKindRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;

/**
 * 活动发布服务实现
 * 通过工厂方法模式实现活动发布的完整流程
 *
 * @author spotlight
 */
@Slf4j
@Service
public class ActivityPublishServiceImpl implements ActivityPublishService {

    @Resource
    private CouponKindRepository couponKindRepository;

    @Resource
    private ActivityConfigRepository activityConfigRepository;

    @Resource
    private ActivityRewardRepository activityRewardRepository;

    /**
     * 第1步：创建优惠券种类/模板
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public CouponKindResp createCouponKind(CouponKindCreateReq request) {
        log.info("开始创建优惠券种类，名称：{}", request.getName());

        // 使用工厂方法从请求创建领域模型
        CouponKind couponKind = CouponKindFactory.createFromRequest(request);

        // 验证优惠券配置
        if (!couponKind.isValid()) {
            throw new IllegalArgumentException("优惠券种类配置无效");
        }

        // 持久化到数据库
        couponKind = couponKindRepository.save(couponKind);

        log.info("优惠券种类创建成功，ID：{}", couponKind.getCouponKindId());

        // 转换为响应DTO
        return CouponKindFactory.toResponse(couponKind);
    }

    /**
     * 第2步：创建活动配置
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createActivityConfig(ActivityConfigCreateReq request) {
        log.info("开始创建活动配置，活动编码：{}", request.getActivityCode());

        // 检查活动编码是否已存在
        ActivityConfig existingActivity = activityConfigRepository.findByActivityCode(request.getActivityCode());
        if (existingActivity != null) {
            throw new IllegalArgumentException("活动编码已存在：" + request.getActivityCode());
        }

        // 使用工厂方法从请求创建领域模型
        ActivityConfig activityConfig = ActivityConfigFactory.createFromRequest(request);

        // 验证活动配置
        if (!activityConfig.isConfigValid()) {
            throw new IllegalArgumentException("活动配置无效");
        }

        // 持久化到数据库
        activityConfig = activityConfigRepository.save(activityConfig);

        log.info("活动配置创建成功，ID：{}，状态：待发布", activityConfig.getActivityConfigId());

        return activityConfig.getActivityConfigId();
    }

    /**
     * 第3步：关联活动与奖励并设置库存
     * 这是最关键的一步，它建立了活动和优惠券模板之间的关联
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Long createActivityReward(ActivityRewardCreateReq request) {
        log.info("开始创建活动奖励，活动ID：{}，奖励ID：{}", request.getActivityId(), request.getRewardId());

        // 验证活动是否存在
        ActivityConfig activityConfig = activityConfigRepository.findById(request.getActivityId());
        if (activityConfig == null) {
            throw new IllegalArgumentException("活动不存在，ID：" + request.getActivityId());
        }

        // 验证奖励是否存在（如果是优惠券类型）
        if (request.getRewardType() == ActivityReward.REWARD_TYPE_COUPON) {
            CouponKind couponKind = couponKindRepository.findById(request.getRewardId());
            if (couponKind == null) {
                throw new IllegalArgumentException("优惠券种类不存在，ID：" + request.getRewardId());
            }
        }

        // 使用工厂方法从请求创建领域模型
        ActivityReward activityReward = ActivityRewardFactory.createFromRequest(request);

        // 验证活动奖励配置
        if (!activityReward.isValid()) {
            throw new IllegalArgumentException("活动奖励配置无效");
        }

        // 持久化到数据库
        activityReward = activityRewardRepository.save(activityReward);

        log.info("活动奖励创建成功，ID：{}，总库存：{}，剩余库存：{}",
                activityReward.getActivityRewardId(),
                activityReward.getStockTotal(),
                activityReward.getStockRemain());

        return activityReward.getActivityRewardId();
    }

    /**
     * 第4步：发布活动
     * 将活动状态从"待发布"改为"进行中"
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public ActivityPublishResp publishActivity(ActivityPublishReq request) {
        log.info("开始发布活动，活动ID：{}，操作人：{}", request.getActivityConfigId(), request.getOperatorId());

        // 查询活动配置
        ActivityConfig activityConfig = activityConfigRepository.findById(request.getActivityConfigId());
        if (activityConfig == null) {
            throw new IllegalArgumentException("活动不存在，ID：" + request.getActivityConfigId());
        }

        // 检查活动是否可以发布
        if (!activityConfig.canPublish()) {
            String message = "活动状态不允许发布或配置无效，当前状态：" + activityConfig.getStatus();
            log.warn(message);
            return buildFailResponse(activityConfig, message);
        }

        // 检查活动是否关联了奖励
        var rewards = activityRewardRepository.findByActivityId(activityConfig.getActivityConfigId());
        if (rewards == null || rewards.isEmpty()) {
            String message = "活动未配置奖励，无法发布";
            log.warn(message);
            return buildFailResponse(activityConfig, message);
        }

        // 执行发布操作（领域模型内部处理状态变更）
        activityConfig.publish();

        // 持久化状态变更
        boolean updateSuccess = activityConfigRepository.update(activityConfig);
        if (!updateSuccess) {
            throw new RuntimeException("活动发布失败，更新数据库失败");
        }

        log.info("活动发布成功，活动ID：{}，活动编码：{}，状态：进行中",
                activityConfig.getActivityConfigId(),
                activityConfig.getActivityCode());

        return buildSuccessResponse(activityConfig);
    }

    /**
     * 一站式创建并发布活动
     * 完整执行步骤1-4的组合操作，适合快速创建活动的场景
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public ActivityPublishResp createAndPublishActivity(
            CouponKindCreateReq couponKindReq,
            ActivityConfigCreateReq activityConfigReq,
            ActivityRewardCreateReq activityRewardReq) {

        log.info("开始一站式创建并发布活动，活动编码：{}", activityConfigReq.getActivityCode());

        try {
            // 第1步：创建优惠券种类
            CouponKindResp couponKindResp = createCouponKind(couponKindReq);
            log.info("步骤1完成：创建优惠券种类，ID：{}", couponKindResp.getCouponKindId());

            // 第2步：创建活动配置
            Long activityConfigId = createActivityConfig(activityConfigReq);
            log.info("步骤2完成：创建活动配置，ID：{}", activityConfigId);

            // 第3步：关联活动与奖励
            activityRewardReq.setActivityId(activityConfigId);
            activityRewardReq.setRewardId(couponKindResp.getCouponKindId());
            if (activityRewardReq.getRewardType() == null) {
                activityRewardReq.setRewardType(ActivityReward.REWARD_TYPE_COUPON);
            }
            Long activityRewardId = createActivityReward(activityRewardReq);
            log.info("步骤3完成：创建活动奖励，ID：{}", activityRewardId);

            // 第4步：发布活动
            ActivityPublishReq publishReq = new ActivityPublishReq();
            publishReq.setActivityConfigId(activityConfigId);
            publishReq.setRemark("系统自动发布");
            ActivityPublishResp publishResp = publishActivity(publishReq);

            log.info("一站式创建并发布活动完成，活动ID：{}，发布结果：{}",
                    activityConfigId, publishResp.getSuccess());

            return publishResp;

        } catch (Exception e) {
            log.error("一站式创建并发布活动失败", e);
            throw e;
        }
    }

    /**
     * 构建成功响应
     */
    private ActivityPublishResp buildSuccessResponse(ActivityConfig activityConfig) {
        ActivityPublishResp resp = new ActivityPublishResp();
        resp.setActivityConfigId(activityConfig.getActivityConfigId());
        resp.setActivityCode(activityConfig.getActivityCode());
        resp.setActivityTitle(activityConfig.getActivityTitle());
        resp.setStatus(activityConfig.getStatus());
        resp.setSuccess(true);
        resp.setMessage("活动发布成功");
        return resp;
    }

    /**
     * 构建失败响应
     */
    private ActivityPublishResp buildFailResponse(ActivityConfig activityConfig, String message) {
        ActivityPublishResp resp = new ActivityPublishResp();
        resp.setActivityConfigId(activityConfig.getActivityConfigId());
        resp.setActivityCode(activityConfig.getActivityCode());
        resp.setActivityTitle(activityConfig.getActivityTitle());
        resp.setStatus(activityConfig.getStatus());
        resp.setSuccess(false);
        resp.setMessage(message);
        return resp;
    }
}

