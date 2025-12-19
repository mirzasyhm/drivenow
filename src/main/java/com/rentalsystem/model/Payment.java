package com.rentalsystem.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Payment {
    private Long paymentId;
    private Long rentalId;
    private BigDecimal amount;
    private String paymentMethod;
    private Timestamp paymentDate;

    public Payment() {}

    public Payment(Long rentalId, BigDecimal amount, String paymentMethod) {
        this.rentalId = rentalId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    public Long getPaymentId() { return paymentId; }
    public void setPaymentId(Long paymentId) { this.paymentId = paymentId; }

    public Long getRentalId() { return rentalId; }
    public void setRentalId(Long rentalId) { this.rentalId = rentalId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public Timestamp getPaymentDate() { return paymentDate; }
    public void setPaymentDate(Timestamp paymentDate) { this.paymentDate = paymentDate; }
}
