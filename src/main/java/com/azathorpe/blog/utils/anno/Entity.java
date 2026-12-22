package com.azathorpe.blog.utils.anno;

import java.lang.annotation.*;

@Target({ElementType.TYPE, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Entity {
    /**
     * 用来指定数据库的表名 如果没有设置的话 就返回类名小写
     *
     * @return 表名
     */
    String schema() default "";
}
