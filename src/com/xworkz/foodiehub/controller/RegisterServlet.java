package com.xworkz.foodiehub.controller;

import com.xworkz.foodiehub.dto.UserDTO;
import com.xworkz.foodiehub.service.UserService;
import com.xworkz.foodiehub.service.UserServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private UserService userService = new UserServiceImpl();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if (!password.equals(confirmPassword)) {
            response.getWriter().println("Passwords do not match");
            return;
        }

        UserDTO user = new UserDTO();

        user.setFullName(name);
        user.setEmail(email);
        user.setPhone(phone);
        user.setPassword(password);

        String result = userService.registerUser(user);

        response.setContentType("text/html");
        response.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<title>FoodieHub - Registration</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +

                        "<div class='container mt-5'>" +
                        "<div class='row justify-content-center'>" +
                        "<div class='col-md-6'>" +

                        "<div class='card shadow'>" +
                        "<div class='card-body text-center p-5'>" +

                        "<div class='alert " +
                        (result.equals("Registration successful") ? "alert-success" : "alert-danger") +
                        "' role='alert'>" +
                        result +
                        "</div>" +

                        "<a href='login.html' class='btn btn-warning'>Go to Login</a>" +
                        "<a href='register.html' class='btn btn-secondary ms-2'>Register Again</a>" +

                        "</div>" +
                        "</div>" +

                        "</div>" +
                        "</div>" +
                        "</div>" +

                        "</body>" +
                        "</html>"
        );
    }
}