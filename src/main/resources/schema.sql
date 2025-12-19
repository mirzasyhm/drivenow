-- Database Schema for DriveNow Rental System
-- Compatible with MySQL 8.0+

DROP DATABASE IF EXISTS rental_db;
CREATE DATABASE rental_db;
USE rental_db;

-- 1. USERS TABLE
CREATE TABLE users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    role VARCHAR(20) DEFAULT 'USER', -- 'USER' or 'ADMIN'
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 2. CARS TABLE
CREATE TABLE cars (
    car_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    make VARCHAR(50) NOT NULL,
    model VARCHAR(50) NOT NULL,
    category VARCHAR(20) NOT NULL, -- 'SEDAN', 'SUV', 'LUXURY'
    daily_rate DECIMAL(10, 2) NOT NULL,
    status VARCHAR(20) DEFAULT 'AVAILABLE', -- 'AVAILABLE', 'RENTED', 'MAINTENANCE'
    image_url VARCHAR(255),
    description VARCHAR(500)
);

-- 3. RENTALS TABLE
CREATE TABLE rentals (
    rental_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    car_id BIGINT NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    total_price DECIMAL(10, 2) NOT NULL,
    status VARCHAR(20) DEFAULT 'PENDING', -- 'PENDING', 'ACTIVE', 'COMPLETED', 'CANCELLED'
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (car_id) REFERENCES cars(car_id)
);

-- 4. PAYMENTS TABLE
CREATE TABLE payments (
    payment_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    rental_id BIGINT NOT NULL,
    amount DECIMAL(10, 2) NOT NULL,
    payment_method VARCHAR(50) NOT NULL, -- 'CREDIT_CARD', 'DEBIT_CARD'
    payment_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (rental_id) REFERENCES rentals(rental_id)
);

-- SEED DATA (For Testing)
INSERT INTO users (email, password_hash, full_name, role) VALUES 
('admin@drivenow.com', 'admin123', 'Super Admin', 'ADMIN'),
('john@example.com', 'user123', 'John Doe', 'USER');

INSERT INTO cars (make, model, category, daily_rate, status, image_url, description) VALUES 
('Toyota', 'Camry', 'SEDAN', 50.00, 'AVAILABLE', 'assets/images/camry.jpg', 'Reliable and fuel efficient sedan.'),
('Honda', 'CR-V', 'SUV', 75.00, 'AVAILABLE', 'assets/images/crv.jpg', 'Spacious SUV perfect for families.'),
('BMW', '3 Series', 'LUXURY', 120.00, 'AVAILABLE', 'assets/images/bmw3.jpg', 'Experience luxury and performance.');
