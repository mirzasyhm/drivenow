package com.rentalsystem.model;

import java.math.BigDecimal;

public class Car {
    private Long carId;
    private String make;
    private String model;
    private String category; // SEDAN, SUV, LUXURY
    private BigDecimal dailyRate;
    private String status; // AVAILABLE, RENTED, MAINTENANCE
    private String imageUrl;
    private String description;

    public Car() {}

    public Car(Long carId, String make, String model, String category, BigDecimal dailyRate, String status, String imageUrl, String description) {
        this.carId = carId;
        this.make = make;
        this.model = model;
        this.category = category;
        this.dailyRate = dailyRate;
        this.status = status;
        this.imageUrl = imageUrl;
        this.description = description;
    }

    public Long getCarId() { return carId; }
    public void setCarId(Long carId) { this.carId = carId; }

    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getDailyRate() { return dailyRate; }
    public void setDailyRate(BigDecimal dailyRate) { this.dailyRate = dailyRate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
