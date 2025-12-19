package com.rentalsystem.dao.impl;

import com.rentalsystem.dao.RentalDAO;
import com.rentalsystem.model.Rental;
import com.rentalsystem.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RentalDAOImpl implements RentalDAO {

    @Override
    public Rental save(Rental rental) {
        String sql = "INSERT INTO rentals (user_id, car_id, start_date, end_date, total_price, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setLong(1, rental.getUserId());
            stmt.setLong(2, rental.getCarId());
            stmt.setDate(3, rental.getStartDate());
            stmt.setDate(4, rental.getEndDate());
            stmt.setBigDecimal(5, rental.getTotalPrice());
            stmt.setString(6, rental.getStatus());

            int affectedRows = stmt.executeUpdate();
            if (affectedRows == 0) throw new SQLException("Creating rental failed.");

            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    rental.setRentalId(generatedKeys.getLong(1));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rental;
    }

    @Override
    public List<Rental> findByUserId(Long userId) {
        List<Rental> rentals = new ArrayList<>();
        // Join with cars to get the model name for display
        String sql = "SELECT r.*, c.make, c.model FROM rentals r JOIN cars c ON r.car_id = c.car_id WHERE r.user_id = ? ORDER BY r.created_at DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setLong(1, userId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Rental r = new Rental();
                r.setRentalId(rs.getLong("rental_id"));
                r.setUserId(rs.getLong("user_id"));
                r.setCarId(rs.getLong("car_id"));
                r.setStartDate(rs.getDate("start_date"));
                r.setEndDate(rs.getDate("end_date"));
                r.setTotalPrice(rs.getBigDecimal("total_price"));
                r.setStatus(rs.getString("status"));
                r.setCreatedAt(rs.getTimestamp("created_at"));
                
                // Populating DTO field
                r.setCarModelName(rs.getString("make") + " " + rs.getString("model"));
                
                rentals.add(r);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rentals;
    }

    @Override
    public void updateStatus(Long rentalId, String status) {
        String sql = "UPDATE rentals SET status = ? WHERE rental_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setLong(2, rentalId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}