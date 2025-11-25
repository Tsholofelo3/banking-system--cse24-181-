package com.makoba.banking.dao;

import com.makoba.banking.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.Statement;

/**
 * Creates tables if missing and seeds a demo user/account.
 */
public final class DBInitializer {

    public static void init() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement s = conn.createStatement()) {

            String customers = """
                CREATE TABLE IF NOT EXISTS customers (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    username TEXT NOT NULL UNIQUE,
                    password TEXT NOT NULL
                );
                """;

            String accounts = """
                CREATE TABLE IF NOT EXISTS accounts (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    customer_id INTEGER NOT NULL,
                    balance REAL NOT NULL DEFAULT 0,
                    FOREIGN KEY(customer_id) REFERENCES customers(id)
                );
                """;

            String transactions = """
                CREATE TABLE IF NOT EXISTS transactions (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    account_id INTEGER NOT NULL,
                    type TEXT NOT NULL,
                    amount REAL NOT NULL,
                    timestamp TEXT NOT NULL,
                    FOREIGN KEY(account_id) REFERENCES accounts(id)
                );
                """;

            s.execute(customers);
            s.execute(accounts);
            s.execute(transactions);

            // seed demo user 'alice' if missing
            String seedUser = """
                INSERT INTO customers (username, password)
                SELECT 'alice','pass1'
                WHERE NOT EXISTS (SELECT 1 FROM customers WHERE username='alice');
                """;
            s.execute(seedUser);

            // ensure alice has an account
            String seedAcc = """
                INSERT INTO accounts (customer_id, balance)
                SELECT c.id, 1000.0 FROM customers c
                WHERE c.username = 'alice' AND NOT EXISTS (
                    SELECT 1 FROM accounts a WHERE a.customer_id = c.id
                );
                """;
            s.execute(seedAcc);

        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize DB", e);
        }
    }
}
