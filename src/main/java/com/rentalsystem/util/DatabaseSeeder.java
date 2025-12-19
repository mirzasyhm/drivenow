package com.rentalsystem.util;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.Statement;
import java.util.stream.Collectors;

public class DatabaseSeeder {

    public static void main(String[] args) {
        System.out.println("Initializing Database...");
        
        // 1. First connect without DB to create it if missing
        try {
            // Re-using the driver loading from DBConnection, but we need a raw connection first
            // to create the DB if it doesn't exist.
            String rawUrl = "jdbc:mysql://localhost:3306/?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
            try (Connection conn = java.sql.DriverManager.getConnection(rawUrl, "root", "admin");
                 Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS rental_db");
                System.out.println("Database 'rental_db' ensured.");
            }
        } catch (Exception e) {
            System.err.println("Could not connect to MySQL to create DB. Check is MySQL running? " + e.getMessage());
            return;
        }

        // 2. Now run the schema script using the main connection
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
            
            InputStream is = DatabaseSeeder.class.getClassLoader().getResourceAsStream("schema.sql");
            if (is == null) {
                System.err.println("schema.sql not found!");
                return;
            }
            
            String sqlScript = new BufferedReader(new InputStreamReader(is))
                    .lines().collect(Collectors.joining("\n"));

            // Split by semicolon to run statements individually (simple parser)
            String[] statements = sqlScript.split(";");
            
            for (String sql : statements) {
                if (sql.trim().isEmpty()) continue;
                stmt.execute(sql);
            }
            
            System.out.println("Schema applied successfully! Tables created and data seeded.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
