package com.rentalsystem.service.impl;

import com.rentalsystem.dao.RentalDAO;
import com.rentalsystem.dao.impl.RentalDAOImpl;
import com.rentalsystem.model.Rental;
import com.rentalsystem.service.RentalService;

import java.math.BigDecimal;
import java.sql.Date;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class RentalServiceImpl implements RentalService {

    private RentalDAO rentalDAO = new RentalDAOImpl();

    @Override
    public Rental bookCar(Long userId, Long carId, Date startDate, Date endDate, BigDecimal dailyRate) {
        // Calculate days
        long days = ChronoUnit.DAYS.between(startDate.toLocalDate(), endDate.toLocalDate());
        if (days < 1) days = 1; // Minimum 1 day

        BigDecimal totalPrice = dailyRate.multiply(BigDecimal.valueOf(days));

        Rental rental = new Rental(userId, carId, startDate, endDate, totalPrice, "PENDING");
        return rentalDAO.save(rental);
    }

    @Override
    public List<Rental> getUserRentals(Long userId) {
        return rentalDAO.findByUserId(userId);
    }
}
