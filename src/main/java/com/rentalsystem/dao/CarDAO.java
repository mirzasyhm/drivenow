package com.rentalsystem.dao;

import com.rentalsystem.model.Car;
import java.util.List;
import java.util.Optional;

public interface CarDAO {
    List<Car> findAllAvailable();
    Optional<Car> findById(Long id);
    // Future: List<Car> findAll(); for admin
}
