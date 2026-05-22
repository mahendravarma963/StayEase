package com.stayease.util;

public class ValidationUtil {

    public static boolean isValidEmail(
            String email
    ) {

        return email != null
                && email.contains("@");
    }

    public static boolean isValidName(
            String name
    ) {

        return name != null
                && !name.isBlank();
    }
}