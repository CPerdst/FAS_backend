package com.l1akr.fas_user.annotation;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Logging {
    /**
     * 具体日志信息
     */
    String message() default "";

    /**
     * 是否记录方法入参
     */
    boolean logRequest() default false;

    /**
     * 是否记录方法返回值
     */
    boolean logResponse() default false;
}
