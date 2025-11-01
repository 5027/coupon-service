package com.spotlight.coupon.domain.model;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class User {

    private String userId;

    /**
     * 用户注册时间
     */
    private LocalDateTime registrationTime;

    /**
     * 判断是否为新用户 (行为方法)
     * 这里的业务规则是：注册时间在7天内的用户被认为是新用户。
     * 这个规则可以根据实际业务需求调整。
     * @return true 如果是新用户, 否则 false
     */
    public boolean isNewUser() {
        // 如果没有注册时间，则认为不是新用户
        if (registrationTime == null) {
            return false;
        }
        // 判断注册时间是否在当前时间的7天之内
        return registrationTime.isAfter(LocalDateTime.now().minusDays(7));
    }
}