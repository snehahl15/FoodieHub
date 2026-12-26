package com.xworkz.foodiehub.dao;

import com.xworkz.foodiehub.dto.UserDTO;
import com.xworkz.foodiehub.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAOImpl implements UserDAO {

    @Override
    public int registerUser(UserDTO user) throws SQLException {

        String query = "INSERT INTO users (full_name, email, phone, password) VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, user.getFullName());
            preparedStatement.setString(2, user.getEmail());
            preparedStatement.setString(3, user.getPhone());
            preparedStatement.setString(4, user.getPassword());

            return preparedStatement.executeUpdate();
        }
    }

    @Override
    public boolean isEmailOrPhoneExists(String email, String phone) throws SQLException {

        String query = "SELECT COUNT(*) FROM users WHERE email = ? OR phone = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, email);
            preparedStatement.setString(2, phone);

            try (ResultSet resultSet = preparedStatement.executeQuery()) {

                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        }

        return false;
    }
}