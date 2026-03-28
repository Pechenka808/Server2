package com.attendance.validation.primitive;

public final class NumberValidators {
    private NumberValidators() {
    }

    public static boolean isPositive(Integer value) {
        return value != null && value > 0;
    }

    public static boolean isInRange(Integer value, int min, int max) {
        return value != null && value >= min && value <= max;
    }
}