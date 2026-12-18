package com.spamdetector;

import java.sql.Connection;
import java.sql.SQLException;

public class TestDB {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            System.out.println("Database Connected Successfully!");

            con.close();

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");

            e.printStackTrace();
        }
    }
}