package com.spamdetector;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SMSHistoryDAO {

    public static void saveHistory(
            String message,
            String prediction,
            double probability) throws SQLException {

        String query = "INSERT INTO SMS_HISTORY "
                + "(MESSAGE, PREDICTION, PROBABILITY) "
                + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, message);
            ps.setString(2, prediction);
            ps.setDouble(3, probability);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("SMS History Saved Successfully!");
            }
        }
    }
}
