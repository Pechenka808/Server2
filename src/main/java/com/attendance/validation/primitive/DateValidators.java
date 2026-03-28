package com.attendance.validation.primitive;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public final class DateValidators {
    private DateValidators() {
    }

    public static boolean isValidIsoDate(String value) {
        if (value == null || value.trim().isEmpty()) {
            return false;
        }

        try {
            LocalDate.parse(value);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static boolean isStartDateBeforeOrEqualEndDate(String startDate, String endDate) {
        if (!isValidIsoDate(startDate) || !isValidIsoDate(endDate)) {
            return false;
        }

        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);

        return !start.isAfter(end);
    }
}