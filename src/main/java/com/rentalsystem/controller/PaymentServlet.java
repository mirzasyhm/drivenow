package com.rentalsystem.controller;

import com.rentalsystem.service.PaymentService;
import com.rentalsystem.service.impl.PaymentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/payment")
public class PaymentServlet extends HttpServlet {

    private PaymentService paymentService = new PaymentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String rentalId = req.getParameter("rentalId");
        String amount = req.getParameter("amount");
        
        req.setAttribute("rentalId", rentalId);
        req.setAttribute("amount", amount);
        req.getRequestDispatcher("payment.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            Long rentalId = Long.parseLong(req.getParameter("rentalId"));
            BigDecimal amount = new BigDecimal(req.getParameter("amount"));
            String method = req.getParameter("paymentMethod");

            // Mock Processing: We assume any card number works
            paymentService.processPayment(rentalId, amount, method);

            resp.sendRedirect("success.jsp");
        } catch (Exception e) {
            req.setAttribute("error", "Payment failed: " + e.getMessage());
            doGet(req, resp);
        }
    }
}
