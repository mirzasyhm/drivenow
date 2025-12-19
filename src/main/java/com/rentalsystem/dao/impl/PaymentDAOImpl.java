package com.rentalsystem.dao.impl;

import com.rentalsystem.dao.PaymentDAO;
import com.rentalsystem.model.Payment;
import com.rentalsystem.util.DBConnection;

import java.sql.*;

public class PaymentDAOImpl implements PaymentDAO {

    @Override
    public Payment save(Payment payment) {
        String sql = "INSERT INTO payments (rental_id, amount, payment_method) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setLong(1, payment.getRentalId());
            stmt.setBigDecimal(2, payment.getAmount());
            stmt.setString(3, payment.getPaymentMethod());

            stmt.executeUpdate();
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    payment.setPaymentId(generatedKeys.getLong(1));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return payment;
    }
}
