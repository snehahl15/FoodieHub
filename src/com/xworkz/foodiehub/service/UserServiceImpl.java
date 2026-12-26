package com.xworkz.foodiehub.service;

import com.xworkz.foodiehub.dao.UserDAO;
import com.xworkz.foodiehub.dao.UserDAOImpl;
import com.xworkz.foodiehub.dto.UserDTO;
import com.xworkz.foodiehub.util.PasswordUtil;

import java.sql.SQLException;

public class UserServiceImpl implements UserService {

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    public String registerUser(UserDTO user) {

        try {

            // Validate user details
            if (user.getFullName() == null || user.getFullName().trim().isEmpty()
                    || user.getEmail() == null || user.getEmail().trim().isEmpty()
                    || user.getPhone() == null || user.getPhone().trim().isEmpty()
                    || user.getPassword() == null || user.getPassword().isEmpty()) {

                System.out.println("Registration failed: All fields are required");
                return "All fields are required";
            }

            // Check duplicate email or phone
            if (userDAO.isEmailOrPhoneExists(user.getEmail(), user.getPhone())) {

                System.out.println("Registration failed: Email or phone already exists");
                return "Email or phone number already exists";
            }

            // Hash password
            String hashedPassword = PasswordUtil.hashPassword(user.getPassword());

            user.setPassword(hashedPassword);

            // Save user details
            int result = userDAO.registerUser(user);

            if (result > 0) {

                System.out.println("Registration successful!");
                System.out.println("User Name: " + user.getFullName());
                System.out.println("User Email: " + user.getEmail());

                return "Registration successful";
            }

            System.out.println("Registration failed: User details not saved");
            return "Registration failed";

        } catch (SQLException e) {

            System.out.println("Database error during registration!");
            e.printStackTrace();

            return "Something went wrong. Please try again later.";
        }
    }
}