package com.example.vulnapp.models;

import java.sql.*;
import java.util.*;

public class DatabaseModel {
    private Connection conn;

    public DatabaseModel() {
        try {
            conn = DriverManager.getConnection("jdbc:sqlite::memory:");
            initDb();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void initDb() throws SQLException {
        Statement stmt = conn.createStatement();
        stmt.execute("CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY, name TEXT, email TEXT, role TEXT)");
        stmt.execute("INSERT INTO users VALUES (1, 'Alice', 'alice@example.com', 'user')");
        stmt.execute("INSERT INTO users VALUES (2, 'Bob', 'bob@example.com', 'admin')");
        stmt.execute("INSERT INTO users VALUES (3, 'Charlie', 'charlie@example.com', 'user')");
    }

    public Object executeQuery(String query) {
        try {
            String sql = "SELECT * FROM users WHERE name LIKE '%" + query + "%'";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            List<Map<String, Object>> results = new ArrayList<>();
            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("id", rs.getInt("id"));
                row.put("name", rs.getString("name"));
                row.put("email", rs.getString("email"));
                row.put("role", rs.getString("role"));
                results.add(row);
            }

            Map<String, Object> result = new HashMap<>();
            result.put("results", results);
            return result;
        } catch (SQLException e) {
            return Map.of("error", e.getMessage());
        }
    }

    public Object executeComplexQuery(Map<String, Object> queryData) {
        try {
            String sql = (String) queryData.get("sql");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            List<Map<String, Object>> results = new ArrayList<>();
            while (rs.next()) {
                Map<String, Object> row = new HashMap<>();
                row.put("id", rs.getInt("id"));
                row.put("name", rs.getString("name"));
                row.put("email", rs.getString("email"));
                row.put("role", rs.getString("role"));
                results.add(row);
            }

            Map<String, Object> result = new HashMap<>();
            result.put("results", results);
            return result;
        } catch (SQLException e) {
            return Map.of("error", e.getMessage());
        }
    }
}
