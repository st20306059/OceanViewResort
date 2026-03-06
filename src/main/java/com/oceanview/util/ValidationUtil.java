package com.oceanview.util;

import java.time.LocalDate;

public class ValidationUtil {

    private ValidationUtil() {}

    public static boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidContactNumber(String contact) {
        return contact != null && contact.matches("\\d{10}");
    }

    public static boolean isValidDateRange(LocalDate checkIn, LocalDate checkOut) {
        return checkIn != null && checkOut != null && checkOut.isAfter(checkIn);
    }

    public static boolean isCheckInFutureOrToday(LocalDate checkIn) {
        return checkIn != null && !checkIn.isBefore(LocalDate.now());
    }

    public static String sanitise(String input) {
        if (input == null) return "";
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#x27;");
    }
}
