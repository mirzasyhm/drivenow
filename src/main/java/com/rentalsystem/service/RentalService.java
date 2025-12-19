package com.rentalsystem.service;

import com.rentalsystem.model.Rental;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

public interface RentalService {
    Rental bookCar(Long userId, Long carId, Date startDate, Date endDate, BigDecimal dailyRate);
    List<Rental> getUserRentals(Long userId);
}
