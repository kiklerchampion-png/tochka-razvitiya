package ru.tochkarazvitiya.library.constants;

import java.util.Map;

/** Единый список инструментов платформы и их системных названий. */
public final class ToolTypes {
    private ToolTypes() {}
    public static final Map<String, String> TITLES = Map.of(
        "materials", "Учебные материалы и объяснения",
        "tests", "Создание тестов",
        "tasks", "Практические задания",
        "upbringing", "Помощник по воспитательной работе"
    );
}
