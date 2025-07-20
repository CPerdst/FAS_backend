package com.l1Akr.merge.annotation;

import java.lang.annotation.*;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RequiredPermission {

    String[] permissions() default {};

    String[] roles() default {};

    boolean requireLogin() default true;

}
