package com.project.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DB {
    private static final String URL = "jdbc:mysql://localhost:3306/room_alloc";
    private static final String USER = "root";
    private static final String PASS = "123456";

    public static Connection getConnection() {



        try {

            // Step 1: connect without DB to create it if missing
//            Connection c = DriverManager.getConnection(URL, USER, PASS);
//            Statement s = c.createStatement();
//            s.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DB);
//            s.close();
//            c.close();

            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}


