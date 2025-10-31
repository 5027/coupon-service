package com.spotlight.coupon.app.service.impl;

import com.spotlight.coupon.app.factory.ActivityHandlerFactory;
import com.spotlight.coupon.app.handler.IActivityHandler;
import com.spotlight.coupon.app.service.CouponService;
import com.spotlight.coupon.client.dto.CouponDTO;
import com.spotlight.coupon.client.facade.ActivityRequest;
import com.spotlight.coupon.client.facade.ActivityResponse;
import com.spotlight.coupon.client.request.CouponClaimReq;
import com.spotlight.coupon.client.response.CouponClaimResp;
import com.spotlight.coupon.domain.model.Activity;
import com.spotlight.coupon.domain.model.Coupon;
import com.spotlight.coupon.domain.repository.ActivityRepository;
import com.spotlight.coupon.domain.repository.CouponRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.annotation.Resource;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 优惠券应用服务实现
 *
 * @author yourcompany
 */
@Slf4j
@Service
public class CouponServiceImpl implements CouponService {

    @Resource
    private CouponRepository couponRepository;

    @Resource
    private ActivityRepository activityRepository;

    @Resource
    private ActivityHandlerFactory activityHandlerFactory;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CouponClaimResp claimCoupon(CouponClaimReq request) {
        log.info("用户领取优惠券, userId={}, activityId={}", request.getUserId(), request.getActivityId());

        // 1. 查询活动
        Activity activity = activityRepository.findById(request.getActivityId());
        if (activity == null) {
            return buildFailResp("活动不存在");
        }

        // 2. 获取活动处理器
        IActivityHandler<ActivityRequest, ActivityResponse> handler = activityHandlerFactory.getHandler(activity.getActivityType());
        if (handler == null) {
            return buildFailResp("不支持的活动类型");
        }

        // 3. 执行领取逻辑
        try {
//            Coupon coupon = handler.handle(request, activity);
//            return CouponClaimResp.builder()
//                    .success(true)
//                    .couponId(coupon.getId())
//                    .couponCode(coupon.getCouponCode())
//                    .message("领取成功")
//                    .build();
            return  null;
        } catch (Exception e) {
            log.error("领取优惠券失败", e);
            return buildFailResp(e.getMessage());
        }
    }

    @Override
    public List<CouponDTO> getUserCoupons(Long userId) {
        List<Coupon> coupons = couponRepository.findByUserId(userId);
        return coupons.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean useCoupon(Long couponId, Long orderId) {
        Coupon coupon = couponRepository.findById(couponId);
        if (coupon == null) {
            throw new RuntimeException("优惠券不存在");
        }

        coupon.use(orderId);
        return couponRepository.update(coupon);
    }

    /**
     * 构建失败响应
     */
    private CouponClaimResp buildFailResp(String message) {
        return CouponClaimResp.builder()
                .success(false)
                .message(message)
                .build();
    }

    /**
     * 转换为 DTO
     */
    private CouponDTO convertToDTO(Coupon coupon) {
        CouponDTO dto = new CouponDTO();
        BeanUtils.copyProperties(coupon, dto);
        return dto;
    }
}

