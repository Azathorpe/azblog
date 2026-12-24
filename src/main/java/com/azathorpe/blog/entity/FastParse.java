package com.azathorpe.blog.entity;

import com.azathorpe.blog.utils.anno.Column;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public abstract class FastParse<T> {
    private final Class<T> entityClass;

    protected FastParse(Class<T> entityClass) {
        this.entityClass = entityClass;
    }


    public void getFromWeb(HttpServletRequest req) {
        // 使用前提:
        // req里面所有Par都是和字段名(or 设置了Column的名)相同
        try {
//            T res = entityClass.getDeclaredConstructor().newInstance();
            Field[] declaredFields = entityClass.getDeclaredFields();
            for (Field field : declaredFields) {
                String fieldName = field.getName();
                if (field.getAnnotation(Column.class) != null && !field.getAnnotation(Column.class).name().isEmpty())
                    fieldName = field.getAnnotation(Column.class).name();

                String col = req.getParameter(fieldName);
                if (col == null || col.isEmpty())
                    continue;
                String setterName =
                        "set" + Character.toUpperCase(field.getName().charAt(0)) + field.getName().substring(1);
                Method setterMethod = entityClass.getMethod(setterName, field.getType());
                // FIXME: 可能会出问题 多review
                // 问题: 只做了int的适配, 有其他可能么?
                if (field.getType() == int.class)
                    setterMethod.invoke(this, Integer.parseInt(col));
                else
                    setterMethod.invoke(this, field.getType().cast(col));
            }
        } catch (InvocationTargetException | NoSuchMethodException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public String simpleView(int tab) {
        try {
            Field[] declaredFields = entityClass.getDeclaredFields();
            StringBuilder sb = new StringBuilder();
            for (Field field : declaredFields) {
                if (Collection.class.isAssignableFrom(field.getType())) {
                    // 如果是数组之类的?
                    // 那就-r 递归调用?
                    Object value = field.get(this);
                    sb.append(indent(tab)).append(field.getName()).append(" = {<br/>");
                    if (value instanceof List<?>) {
                        for (Object o : (List<?>) value) {
                            sb.append(indent(tab));
                            if (o instanceof FastParse<?>) {
                                sb.append(((FastParse<?>) o).simpleView(tab + 1)).append("<br/>");
                            } else {
                                sb.append(o.toString()).append("<br/>");
                            }
                        }
                    }
                    sb.append(indent(tab)).append("}<br/>");
                } else {
                    String fieldName = field.getName();
//                    if (field.getAnnotation(Column.class) != null && !field.getAnnotation(Column.class).name().isEmpty())
//                        fieldName = field.getAnnotation(Column.class).name();
                    String getterName = "get" + Character.toUpperCase(fieldName.charAt(0)) + fieldName.substring(1);
                    Method getterMethod = entityClass.getMethod(getterName);
                    Object invoked = getterMethod.invoke(this);
                    sb.append(indent(tab));
                    if (invoked == null)
                        sb.append(fieldName).append(" = ").append("null").append("<br/>");
                    else
                        sb.append(fieldName).append(" = ").append(invoked).append("<br/>");
                }
            }
            return sb.toString();
        } catch (InvocationTargetException | NoSuchMethodException | IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public String simpleView() {
        return simpleView(0);
    }

    private static String indent(int tab) {
        return "&nbsp;&nbsp;&nbsp;&nbsp;".repeat(tab);
        // 想用中文全角宽度可用 "&emsp;".repeat(tab)
    }
}
