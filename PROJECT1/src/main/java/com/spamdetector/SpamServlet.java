package com.spamdetector;

import java.io.IOException;
import java.sql.SQLException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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

        request.setCharacterEncoding("UTF-8");

        String message = request.getParameter("message");

        if (message == null || message.trim().isEmpty()) {

            response.sendError(
                HttpServletResponse.SC_BAD_REQUEST,
                "Please enter an SMS message."
            );

            return;
        }

        try {

            String result = FlaskConnection.predict(message);

            String prediction = extractString(result, "prediction");

            double hamProbability =
                    extractNumber(result, "ham_probability");

            double spamProbability =
                    extractNumber(result, "spam_probability");

            double probability;

            if ("SPAM".equalsIgnoreCase(prediction)) {
                probability = spamProbability;
            } else if ("HAM".equalsIgnoreCase(prediction)) {
                probability = hamProbability;
            } else {
                throw new ServletException(
                    "Invalid prediction received from Flask API."
                );
            }

            SMSHistoryDAO.saveHistory(
                message,
                prediction,
                probability
            );

            request.setAttribute("message", message);
            request.setAttribute("result", result);

            // Step 7: Display result
            request.getRequestDispatcher("/result.jsp")
                   .forward(request, response);

        } catch (IOException | SQLException e) {

            throw new ServletException(
                "Error processing SMS or saving history.",
                e
            );
        }
    }

    // Extract String values from JSON
    private String extractString(String json, String key) {

        Pattern pattern = Pattern.compile(
            "\"" + Pattern.quote(key) + "\"\\s*:\\s*\"([^\"]+)\""
        );

        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return matcher.group(1);
        }

        throw new IllegalArgumentException(
            "Missing JSON field: " + key
        );
    }

    // Extract numeric values from JSON
    private double extractNumber(String json, String key) {

        Pattern pattern = Pattern.compile(
            "\"" + Pattern.quote(key) + "\"\\s*:\\s*(-?\\d+(?:\\.\\d+)?)"
        );

        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }

        throw new IllegalArgumentException(
            "Missing JSON field: " + key
        );
    }
}