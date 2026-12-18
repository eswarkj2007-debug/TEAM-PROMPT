package com.spamdetector;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	
    private static final String URL =
            "jdbc:oracle:thin:@//localhost:1521/XEPDB1";

    private static final String USERNAME = "ESWARORACLE";

    private static final String PASSWORD = "Eswar2007";

    public static Connection getConnection() throws SQLException {

        try {

            Class.forName("oracle.jdbc.OracleDriver");

            System.out.println("Oracle JDBC Driver Loaded Successfully!");

            return DriverManager.getConnection(
                    URL,
                    USERNAME,
                    PASSWORD
            );

        } catch (ClassNotFoundException e) {

            System.out.println("Oracle JDBC Driver NOT Found!");

            throw new SQLException(e);
        }
    }
}