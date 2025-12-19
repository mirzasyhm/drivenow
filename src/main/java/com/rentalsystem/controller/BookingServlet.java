package com.rentalsystem.controller;

import com.rentalsystem.model.Car;
import com.rentalsystem.model.Rental;
import com.rentalsystem.model.User;
import com.rentalsystem.service.CarService;
import com.rentalsystem.service.RentalService;
import com.rentalsystem.service.impl.CarServiceImpl;
import com.rentalsystem.service.impl.RentalServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.Date;
import java.util.Optional;

@WebServlet("/book")
public class BookingServlet extends HttpServlet {

    private CarService carService = new CarServiceImpl();
    private RentalService rentalService = new RentalServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Ensure user is logged in
        HttpSession session = req.getSession();
        if (session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp?message=Please login to book a car");
            return;
        }

        String carIdStr = req.getParameter("carId");
        if (carIdStr != null) {
            Long carId = Long.parseLong(carIdStr);
            Optional<Car> carOpt = carService.getCarById(carId);
            if (carOpt.isPresent()) {
                req.setAttribute("car", carOpt.get());
                req.getRequestDispatcher("booking.jsp").forward(req, resp);
                return;
            }
        }
        resp.sendRedirect("cars");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        
        if (user == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        try {
            Long carId = Long.parseLong(req.getParameter("carId"));
            Date startDate = Date.valueOf(req.getParameter("startDate"));
            Date endDate = Date.valueOf(req.getParameter("endDate"));
            
            // Re-fetch car to get daily rate securely
            Optional<Car> carOpt = carService.getCarById(carId);
            if (!carOpt.isPresent()) {
                throw new RuntimeException("Car not found");
            }

            Rental rental = rentalService.bookCar(user.getUserId(), carId, startDate, endDate, carOpt.get().getDailyRate());
            
            // Redirect to payment or confirmation
            // For now, let's go to a mock confirmation/payment page
            resp.sendRedirect("payment.jsp?rentalId=" + rental.getRentalId() + "&amount=" + rental.getTotalPrice());

        } catch (Exception e) {
            req.setAttribute("error", "Booking failed: " + e.getMessage());
            doGet(req, resp);
        }
    }
}
