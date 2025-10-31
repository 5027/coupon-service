package com.spotlight.coupon.infrastructure.external;

/**
 * 用户服务客户端 (外部服务调用)
 *
 * @author yourcompany
 */
public interface UserServiceClient {

    /**
     * 校验用户是否存在
     *
     * @param userId 用户ID
     * @return 是否存在
     */
    boolean checkUserExists(Long userId);

    /**
     * 获取用户等级
     *
     * @param userId 用户ID
     * @return 用户等级
     */
    Integer getUserLevel(Long userId);
}

