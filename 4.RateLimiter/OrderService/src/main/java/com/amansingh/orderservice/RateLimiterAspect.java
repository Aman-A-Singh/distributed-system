package com.amansingh.orderservice;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class RateLimiterAspect {
    @Around("@annotation(customRateLimiter)")
    public Object rateLimit(ProceedingJoinPoint joinPoint) throws Throwable {

        //custom rate limiting logic, if request accepted, invoke the method
        return joinPoint.proceed();
    }
}
