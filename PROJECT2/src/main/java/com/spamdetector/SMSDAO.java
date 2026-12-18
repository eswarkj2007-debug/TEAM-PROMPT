package com.spamdetector;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SMSDAO {

    public static boolean saveSMS(String message,
                                  String prediction,
                                  double probability) {

        String query = "INSERT INTO SMS_HISTORY "
                + "(MESSAGE, PREDICTION, PROBABILITY) "
                + "VALUES (?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, message);
            ps.setString(2, prediction);
            ps.setDouble(3, probability);

            int rows = ps.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }
}