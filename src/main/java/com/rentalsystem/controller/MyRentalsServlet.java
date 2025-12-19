package com.rentalsystem.controller;

import com.rentalsystem.model.Rental;
import com.rentalsystem.model.User;
import com.rentalsystem.service.RentalService;
import com.rentalsystem.service.impl.RentalServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/my-rentals")
public class MyRentalsServlet extends HttpServlet {

    private RentalService rentalService = new RentalServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            resp.sendRedirect("login");
            return;
        }

        List<Rental> rentals = rentalService.getUserRentals(user.getUserId());
        req.setAttribute("rentals", rentals);
        req.getRequestDispatcher("my-rentals.jsp").forward(req, resp);
    }
}
