package com.rentalsystem.dao;

import com.rentalsystem.model.Rental;
import java.util.List;

public interface RentalDAO {
    Rental save(Rental rental);
    List<Rental> findByUserId(Long userId);
    void updateStatus(Long rentalId, String status);
}
