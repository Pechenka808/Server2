package com.attendance.validation.primitive;

public final class StringValidators {
    private StringValidators() {
    }

    public static boolean isNotNullOrBlank(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static boolean hasMaxLength(String value, int maxLength) {
        return value != null && value.length() <= maxLength;
    }

    public static boolean hasMinLength(String value, int minLength) {
        return value != null && value.length() >= minLength;
    }

    public static boolean containsOnlyLettersSpacesHyphen(String value) {
        return value != null && value.matches("[A-Za-zА-Яа-яЁё\\-\\s]+");
    }

    public static boolean isValidStudentStatus(String value) {
        return value != null &&
                (value.equals("STUDYING")
                        || value.equals("ACADEMIC_LEAVE")
                        || value.equals("EXPELLED"));
    }

    public static boolean isValidTeacherStatus(String value) {
        return value != null &&
                (value.equals("ACTIVE")
                        || value.equals("ARCHIVED"));
    }
}