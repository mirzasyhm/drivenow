package com.rentalsystem.service;

import com.rentalsystem.model.User;
import java.util.Optional;

public interface UserService {
    User registerUser(String fullName, String email, String password);
    Optional<User> login(String email, String password);
}
