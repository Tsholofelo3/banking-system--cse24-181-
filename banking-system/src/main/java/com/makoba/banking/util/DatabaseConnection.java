package com.makoba.banking.util;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * Simple SQLite connection helper.
 */
public class DatabaseConnection {
    private static final String URL = "jdbc:sqlite:banking.db";

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
