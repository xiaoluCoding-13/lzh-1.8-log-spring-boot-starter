package com.lzh.log.annotation;

import java.lang.annotation.*;

/**
 * @author zhehen.lu
 * @date 2025/08/10 09:48
 */
@Documented
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Log {
    boolean isPrintResult() default true;

    String module() default "";

    String opType() default "";

    String opDesc() default "";
}
