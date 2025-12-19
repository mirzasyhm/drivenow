package com.rentalsystem.service.impl;

import com.rentalsystem.dao.PaymentDAO;
import com.rentalsystem.dao.RentalDAO;
import com.rentalsystem.dao.impl.PaymentDAOImpl;
import com.rentalsystem.dao.impl.RentalDAOImpl;
import com.rentalsystem.model.Payment;
import com.rentalsystem.service.PaymentService;

import java.math.BigDecimal;

public class PaymentServiceImpl implements PaymentService {

    private PaymentDAO paymentDAO = new PaymentDAOImpl();
    private RentalDAO rentalDAO = new RentalDAOImpl();

    @Override
    public void processPayment(Long rentalId, BigDecimal amount, String method) {
        // 1. Save payment record
        Payment payment = new Payment(rentalId, amount, method);
        paymentDAO.save(payment);

        // 2. Update rental status
        rentalDAO.updateStatus(rentalId, "ACTIVE");
    }
}
