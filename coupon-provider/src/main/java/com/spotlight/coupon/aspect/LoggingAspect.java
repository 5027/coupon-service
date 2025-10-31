package com.spotlight.coupon.aspect;

import com.alibaba.fastjson2.JSON;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

/**
 * 日志切面
 *
 * @author yourcompany
 */
@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Pointcut("execution(* com.spotlight.coupon.controller..*.*(..))")
    public void controllerPointcut() {
    }

    @Around("controllerPointcut()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        Object[] args = joinPoint.getArgs();

        log.info("开始执行 {}.{}, 参数: {}", className, methodName, JSON.toJSONString(args));

        long startTime = System.currentTimeMillis();
        Object result = null;
        try {
            result = joinPoint.proceed();
            long endTime = System.currentTimeMillis();
            log.info("执行完成 {}.{}, 耗时: {}ms, 结果: {}", 
                    className, methodName, (endTime - startTime), JSON.toJSONString(result));
            return result;
        } catch (Throwable e) {
            long endTime = System.currentTimeMillis();
            log.error("执行异常 {}.{}, 耗时: {}ms, 异常: {}", 
                    className, methodName, (endTime - startTime), e.getMessage(), e);
            throw e;
        }
    }
}

