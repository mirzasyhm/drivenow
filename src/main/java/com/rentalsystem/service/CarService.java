package com.rentalsystem.service;

import com.rentalsystem.model.Car;
import java.util.List;
import java.util.Optional;

public interface CarService {
    List<Car> getAvailableCars();
    Optional<Car> getCarById(Long id);
}
