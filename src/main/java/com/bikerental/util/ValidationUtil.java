package com.bikerental.util;
import java.time.LocalDate;
import java.util.regex.Pattern;
public final class ValidationUtil {
    private static final Pattern EMAIL = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private ValidationUtil() {}
    public static boolean email(String value) { return value != null && EMAIL.matcher(value).matches(); }
    public static boolean phone(String value) { return value != null && value.matches("[0-9]{10,15}"); }
    public static boolean futureOrToday(LocalDate date) { return date != null && !date.isBefore(LocalDate.now()); }
}