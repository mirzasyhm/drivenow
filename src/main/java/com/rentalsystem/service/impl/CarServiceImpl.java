package com.rentalsystem.service.impl;

import com.rentalsystem.dao.CarDAO;
import com.rentalsystem.dao.impl.CarDAOImpl;
import com.rentalsystem.model.Car;
import com.rentalsystem.service.CarService;

import java.util.List;
import java.util.Optional;

public class CarServiceImpl implements CarService {

    private CarDAO carDAO = new CarDAOImpl();

    @Override
    public List<Car> getAvailableCars() {
        return carDAO.findAllAvailable();
    }

    @Override
    public Optional<Car> getCarById(Long id) {
        return carDAO.findById(id);
    }
}
