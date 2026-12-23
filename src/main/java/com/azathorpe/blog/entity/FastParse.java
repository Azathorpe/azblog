package com.azathorpe.blog.entity;

import com.azathorpe.blog.utils.anno.Column;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class FastParse {
    private final Class<?> entityClass;

    protected FastParse(Class<?> entityClass) {
        this.entityClass = entityClass;
    }


    public static User getFromWeb(HttpServletRequest req) {
        // 使用前提:
        // req里面所有Par都是和字段名(or 设置了Column的名)相同
        User res = new User();
        try {
            Field[] declaredFields = User.class.getDeclaredFields();
            for (Field field : declaredFields) {
                String fieldName = field.getName();
                if (field.getAnnotation(Column.class) != null && !field.getAnnotation(Column.class).name().isEmpty())
                    fieldName = field.getAnnotation(Column.class).name();

                String col = req.getParameter(fieldName);
                if (col == null || col.isEmpty())
                    continue;
                String setterName =
                        "set" + Character.toUpperCase(field.getName().charAt(0)) + field.getName().substring(1);
                Method setterMethod = User.class.getMethod(setterName, field.getType());
                // FIXME: 可能会出问题 多review
                // 问题: 只做了int的适配, 有其他可能么?
                if (field.getType() == int.class)
                    setterMethod.invoke(res, Integer.parseInt(col));
                else
                    setterMethod.invoke(res, field.getType().cast(col));
            }
        } catch (InvocationTargetException | NoSuchMethodException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }

        return res;
    }
}
