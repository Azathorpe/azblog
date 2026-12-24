package com.azathorpe.blog.utils;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public interface IRepository {
    int executeUpdate(String sql, Object... parma) throws SQLException;

    List<Integer> executeUpdateWithId(String sql, Object... parma) throws SQLException;

    ResultSet executeQuery(String sql, Object... parma) throws SQLException;

    Connection createConnection();
}
