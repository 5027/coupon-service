package com.spotlight.coupon.app.factory;

import com.spotlight.coupon.client.request.CouponKindCreateReq;
import com.spotlight.coupon.client.response.CouponKindResp;
import com.spotlight.coupon.domain.model.CouponKind;
import org.springframework.beans.BeanUtils;

/**
 * 优惠券种类工厂
 * 负责领域模型、DTO之间的转换
 *
 * @author spotlight
 */
public class CouponKindFactory {

    /**
     * 从创建请求构建领域模型
     */
    public static CouponKind createFromRequest(CouponKindCreateReq request) {
        if (request == null) {
            return null;
        }
        CouponKind couponKind = new CouponKind();
        BeanUtils.copyProperties(request, couponKind);
        return couponKind;
    }

    /**
     * 领域模型转响应DTO
     */
    public static CouponKindResp toResponse(CouponKind couponKind) {
        if (couponKind == null) {
            return null;
        }
        CouponKindResp resp = new CouponKindResp();
        BeanUtils.copyProperties(couponKind, resp);
        return resp;
    }
}
