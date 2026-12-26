
package com.xworkz.foodiehub.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/foodiehub_db";

    private static final String USERNAME = "root";

    private static final String PASSWORD =
            System.getenv("Sneha@15");

    public static Connection getConnection() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
