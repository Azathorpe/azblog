package com.azathorpe.blog.utils;

import com.azathorpe.blog.utils.anno.func.ResultSetHandler;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public interface IRepository {
    int executeUpdate(String sql, Object... parma) throws SQLException;

    List<Integer> executeUpdateWithId(String sql, Object... parma) throws SQLException;

    /**
     * 代替查询
     */
    <R> R executeQuery(String sql, ResultSetHandler<R> handler, Object... parma);

    /**
     * 注意到Connection 和 PreparedStatement的生命周期影响ResultSet
     * 现已弃用
     */
    @Deprecated
    ResultSet executeQuery(String sql, Object... parma) throws SQLException;

    Connection createConnection();
}
