package com.tap.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static String requiredEnv(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing database configuration: " + name);
        }
        return value;
    }

    public static Connection getConnection() {
        String url = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/foody");
        String username = requiredEnv("DB_USERNAME");
        String password = requiredEnv("DB_PASSWORD");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, username, password);
        } catch (ClassNotFoundException | SQLException e) {
            throw new IllegalStateException("Unable to connect to the Foody database.", e);
        }
    }
}
