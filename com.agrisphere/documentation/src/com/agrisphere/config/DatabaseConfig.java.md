# DatabaseConfig.java

## Source Code
```java
package com.agrisphere.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConfig {

    private static final String URL = "jdbc:sqlite:agrisphere.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Create Users Table
            String createUsersTable = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "email TEXT UNIQUE NOT NULL," +
                    "password_hash TEXT NOT NULL," +
                    "first_name TEXT," +
                    "last_name TEXT," +
                    "role TEXT," +
                    "company_name TEXT," +
                    "country TEXT," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ");";
            stmt.execute(createUsersTable);

            // You can add more tables here for products, orders, inventory, etc.
            // Keeping it isolated to users for now as a proof of concept

            System.out.println("SQLite Database initialized successfully.");
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }
}
```

## Important Parts & Notes
- **SQLite URL**: Defines the database file name as `agrisphere.db` in the project root.
- **`getConnection()`**: Utility method used by repositories to obtain a JDBC connection to the database.
- **`initializeDatabase()`**: 
    - Automatically creates the `users` table if it doesn't exist.
    - This is called by `UserRepository` on startup to ensure a consistent environment.
    - Note: Currently only handles the Users table; other entities (Products, Orders) might still use in-memory collections or need additional tables.
