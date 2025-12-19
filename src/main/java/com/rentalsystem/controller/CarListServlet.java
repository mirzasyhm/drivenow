package com.rentalsystem.controller;

import com.rentalsystem.model.Car;
import com.rentalsystem.service.CarService;
import com.rentalsystem.service.impl.CarServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/cars")
public class CarListServlet extends HttpServlet {

    private CarService carService = new CarServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Car> cars = carService.getAvailableCars();
        req.setAttribute("cars", cars);
        req.getRequestDispatcher("cars.jsp").forward(req, resp);
    }
}
