package com.project.stockportfolio.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class ExceptionAspect {

    @AfterThrowing(pointcut = "execution(* com.project.stockportfolio.serviceimpl.*.*(..))", throwing = "exception")
    public void logException(JoinPoint joinPoint, Exception exception) {

        log.error("Exception in Method : {}", joinPoint.getSignature().getName());

        log.error("Exception Message : {}", exception.getMessage());
    }
}