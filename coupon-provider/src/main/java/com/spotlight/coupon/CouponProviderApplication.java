package com.spotlight.coupon;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * 优惠券服务启动类
 *
 * @author yourcompany
 */
@EnableDubbo
@EnableScheduling
@SpringBootApplication
public class CouponProviderApplication {

    public static void main(String[] args) {
        SpringApplication.run(CouponProviderApplication.class, args);
    }
}

