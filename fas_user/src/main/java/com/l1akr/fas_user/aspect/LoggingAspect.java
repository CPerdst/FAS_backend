package com.l1akr.fas_user.aspect;

import com.l1akr.fas_user.annotation.Logging;
import com.l1akr.fas_user.properties.FasUserProperties;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LoggingAspect {

    @Autowired
    FasUserProperties fasUserProperties;

    @Around("@annotation(com.l1akr.fas_user.annotation.Logging)")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();

        String className = methodSignature.getDeclaringTypeName();
        String methodName = methodSignature.getName();
        Logging logging = methodSignature.getMethod().getAnnotation(Logging.class);
        long startTime = System.currentTimeMillis();

        try {
            // 🌱 打印入参
            if (fasUserProperties.getLoggingEnabled() && logging != null && logging.logRequest()) {
                Object[] args = joinPoint.getArgs();
                log.info("{}.{} 入参: {}", className, methodName, Arrays.toString(args));
            }

            // 执行原方法
            if (fasUserProperties.getLoggingEnabled())
                log.info("执行 {}.{}: {}", className, methodName, logging != null ? logging.message() : "");
            Object result = joinPoint.proceed();

            // 🌸 打印返回值
            if (fasUserProperties.getLoggingEnabled() && logging != null && logging.logResponse()) {
                log.info("{}.{} 返回: {}", className, methodName, result);
            }

            long elapsedTime = System.currentTimeMillis() - startTime;
            if (fasUserProperties.getLoggingEnabled())
                log.info("{}.{} 执行耗时: {} ms", className, methodName, elapsedTime);

            return result;
        } catch (Throwable ex) {
            long elapsedTime = System.currentTimeMillis() - startTime;
            if (fasUserProperties.getLoggingEnabled())
                log.error("{}.{} 异常: {}, 耗时: {} ms", className, methodName, ex.getMessage(), elapsedTime, ex);
            throw ex; // 继续向上传递异常
        }
    }

}
