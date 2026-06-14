package com.mcsp.userservice.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ExecutionTimeException {

    @Pointcut("execution(* com.mcsp.userservice.Controller.*.*(..))")
    public void controllerMethods() {}

    @Around("controllerMethods()")
    public Object measureExecutionTime(ProceedingJoinPoint pjp) throws Throwable {
        long startTime = System.currentTimeMillis();
        try {
            return pjp.proceed();
        } finally {
           long endTime = System.currentTimeMillis();
           long executionTime = endTime - startTime;
           String signature = pjp.getSignature().toShortString();
           log.info("Execution time of {}: {} ms", signature, executionTime);
        }
    }
}
