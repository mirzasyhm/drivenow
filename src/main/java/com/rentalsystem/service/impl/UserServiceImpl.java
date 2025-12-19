package com.rentalsystem.service.impl;

import com.rentalsystem.dao.UserDAO;
import com.rentalsystem.dao.impl.UserDAOImpl;
import com.rentalsystem.model.User;
import com.rentalsystem.service.UserService;

import java.util.Optional;

public class UserServiceImpl implements UserService {

    private UserDAO userDAO = new UserDAOImpl(); 

    @Override
    public User registerUser(String fullName, String email, String password) {
        if (userDAO.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        User newUser = new User(email, password, fullName, "USER");
        return userDAO.save(newUser);
    }

    @Override
    public Optional<User> login(String email, String password) {
        Optional<User> userOpt = userDAO.findByEmail(email);
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (user.getPasswordHash().equals(password)) {
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }
}