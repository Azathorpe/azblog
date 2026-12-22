package com.azathorpe.blog.utils;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public interface IRepository {
    int executeUpdate(String sql, Object... parma) throws SQLException;

    ResultSet executeQuery(String sql, Object... parma) throws SQLException;

    Connection createConnection();
}
