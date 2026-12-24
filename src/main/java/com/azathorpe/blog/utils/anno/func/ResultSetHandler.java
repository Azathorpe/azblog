package com.azathorpe.blog.utils.anno.func;

import java.lang.reflect.InvocationTargetException;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 用于ResultSet的解析 防止Conn 和 Stat的生命周期结束导致的rs结束
 */
public interface ResultSetHandler<R> {
    R accept(ResultSet rs)
            throws SQLException, InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException;
}
