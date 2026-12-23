package com.project.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {
    private static final String URL = "jdbc:mysql://localhost:3306/room_alloc";

    public static Connection getConnection() {
        String user = System.getenv("DB_USERNAME");
        String password = System.getenv("DB_PASSWORD");
        if (user == null || password == null) {
            throw new IllegalStateException("Set DB_USERNAME and DB_PASSWORD before starting.");
        }
        try {
            return DriverManager.getConnection(URL, user, password);
        } catch (SQLException e) {
            throw new IllegalStateException("Could not connect to room_alloc", e);
        }
    }
}
