package ru.tochkarazvitiya.library.utils;

public final class TextUtils {
    private TextUtils() {}
    public static String safeTrim(String value) {
        return value == null ? "" : value.trim();
    }
}
