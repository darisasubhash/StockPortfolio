package com.project.stockportfolio.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.util.Set;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
    private static final Set<String> SENSITIVE_METHODS =
            Set.of("login", "register", "changePassword", "resetPassword", "forgotPassword");

    @Before("execution(* com.project.stockportfolio.serviceimpl.*.*(..))")
    public void logBefore(JoinPoint joinPoint) {

        log.info("Entering Method : {}", joinPoint.getSignature().getName());
    }

    @AfterReturning(pointcut = "execution(* com.project.stockportfolio.serviceimpl.*.*(..))", returning = "result")
    public void logAfter(JoinPoint joinPoint, Object result) {

        log.info("Exiting Method : {}", joinPoint.getSignature().getName());
        String methodName = joinPoint.getSignature().getName();
        if(SENSITIVE_METHODS.contains(methodName)) {
            log.info("Returned Value : [PROTECTED]");
            return;
        }
        log.info("Returned Value : {}", result);
    }
}