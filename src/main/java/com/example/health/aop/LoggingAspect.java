package com.example.health.aop;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.*;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // pointcut for all controllers inside com.example.health.controller
    @Pointcut("within(com.example.health.controller..*)")
    public void controllerLayer() {}

    @Around("controllerLayer()")
    public Object logAroundController(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String methodName = signature.getDeclaringType().getSimpleName() + "." + signature.getName();

        Object[] args = joinPoint.getArgs();
        logger.info(">> Entering: {} with args={}", methodName, Arrays.toString(args));

        try {
            Object result = joinPoint.proceed();
            logger.info("<< Exiting: {} with result={}", methodName, result);
            return result;
        } catch (Throwable t) {
            logger.error("!! Exception in {}: {}", methodName, t.getMessage(), t);
            throw t;
        }
    }
}