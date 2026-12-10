package com.college.server_2027_year_b.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.sql.*;

@Component
public class DB {

    @Value("${db.url}")
    private String url;

    @Value("${db.username}")
    private String username;

    @Value("${db.password}")
    private String password;

    public Connection getConnection() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL driver is missing", e);
        }

        return DriverManager.getConnection(
                url,
                username,
                password
        );
    }

    public void printNames() {

        String sql = "SELECT firstname FROM users WHERE firstname LIKE ?";

        try (Connection connection = getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setString(1, "%A%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                String name = rs.getString("firstname");

                System.out.println(name);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}