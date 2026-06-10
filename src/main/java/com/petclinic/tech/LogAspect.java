package com.petclinic.tech;

import java.util.concurrent.TimeUnit;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;

@Aspect
@Component
public class LogAspect {

    private final static Logger logger = LoggerFactory.getLogger(LogAspect.class);

    @Before("execution(* com.petclinic..*Service.*(..))")
    public void loggedBeforeCalledMethod(JoinPoint joinPoint) {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getName();

        logger.info("{} {} has been called", className, methodName);
    }

    @Around("execution(* com.petclinic..*Service.*(..))")
    public Object loggedAroundMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        StopWatch stopWatch = new StopWatch();
        stopWatch.start();

        logger.info("Function called: {}", joinPoint.getSignature());

        Object result = joinPoint.proceed();

        stopWatch.stop();

        logger.info("time spent: {} ms", stopWatch.getTotalTime(TimeUnit.MILLISECONDS));

        return result;
    }

}
