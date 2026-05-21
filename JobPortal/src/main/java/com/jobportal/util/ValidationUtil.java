package com.jobportal.util;

public class ValidationUtil {

    // Gmail validation
    public static void validateGmail(String email) {

        if (email == null ||
                !email.matches("^[A-Za-z0-9+_.-]+@gmail\\.com$")) {

            throw new RuntimeException("Only Gmail emails are allowed");
        }
    }

    // Empty check
    public static void validateNotEmpty(String value, String fieldName) {

        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException(fieldName + " cannot be empty");
        }
    }
}