package com.jdbc;

import com.jdbc.InputUtil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    private static final String jdbcURL = "jdbc:mysql://localhost:3306/";
    private static final String username = "root";
    private static final String password = "Chenchu@1931";

    public static Connection getconnectionToServer() throws SQLException {
        return DriverManager.getConnection(jdbcURL, username, password);
    }

    public static Connection getConnection() throws SQLException {
        String dbName = InputUtil.getDbName();
        if (dbName == null || dbName.isEmpty()) {
            throw new SQLException("Database name is not set.");
        }
        return DriverManager.getConnection(jdbcURL + dbName, username, password);
    }
}