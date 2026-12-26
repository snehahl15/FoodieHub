package com.xworkz.foodiehub.dao;


import com.xworkz.foodiehub.dto.UserDTO;

import java.sql.SQLException;

public interface UserDAO {

    int registerUser(UserDTO user) throws  SQLException;

    boolean isEmailOrPhoneExists(String email, String phone) throws SQLException;
}