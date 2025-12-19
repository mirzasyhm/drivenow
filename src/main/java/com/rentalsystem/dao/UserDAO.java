package com.rentalsystem.dao;

import com.rentalsystem.model.User;
import java.util.Optional;

public interface UserDAO {
    Optional<User> findByEmail(String email);
    User save(User user);
    // Add other methods as needed (findById, update, etc.)
}
