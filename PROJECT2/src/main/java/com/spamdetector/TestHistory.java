package com.spamdetector;

public class TestHistory {

    public static void main(String[] args) {

        try {
            SMSHistoryDAO.saveHistory(
                "Congratulations! You won a free prize.",
                "SPAM",
                98.75
            );

            System.out.println("Test Completed!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}