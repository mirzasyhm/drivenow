package com.rentalsystem.service;

import java.math.BigDecimal;

public interface PaymentService {
    void processPayment(Long rentalId, BigDecimal amount, String method);
}
