package com.spamdetector;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/predict")
public class SpamServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        // Receive SMS message from frontend
        String message = request.getParameter("message");

        // Set response type
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        PrintWriter out = response.getWriter();

        // Check whether message is empty
        if (message == null || message.trim().isEmpty()) {

            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);

            out.println("{\"error\":\"Please enter an SMS message\"}");

            return;
        }
     // Display received message in Eclipse console
        System.out.println("Received SMS: " + message);

        // Temporary prediction
        String prediction = "PENDING";
        double probability = 0.0;

        // Save SMS into Oracle Database
        boolean saved = SMSDAO.saveSMS(
                message,
                prediction,
                probability
        );

        // Send response
        if (saved) {

            out.println("{\"status\":\"success\","
                    + "\"message\":\"SMS saved successfully\"}");

        } else {

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );

            out.println("{\"error\":\"Unable to save SMS\"}");
        }
    }}