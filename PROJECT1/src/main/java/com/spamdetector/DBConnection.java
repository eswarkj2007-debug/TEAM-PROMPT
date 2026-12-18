package com.spamdetector;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

import oracle.jdbc.OracleDriver;

public class DBConnection {

    private static final String URL =
            "jdbc:oracle:thin:@//localhost:1521/XEPDB1";

    private static final String USERNAME = "ESWARORACLE";

    private static final String PASSWORD = "Eswar2007";

    public static Connection getConnection() throws SQLException {

        OracleDriver driver = new OracleDriver();
        Properties properties = new Properties();

        properties.setProperty("user", USERNAME);
        properties.setProperty("password", PASSWORD);

        Connection con = driver.connect(URL, properties);

        if (con != null) {
            System.out.println("Oracle Database Connected Successfully!");
        } else {
            throw new SQLException("Unable to connect to Oracle Database!");
        }

        return con;
    }
}