package ru.tochkarazvitiya.library.ai;

/** Абстракция провайдера: при смене ИИ-сервиса меняется реализация, а не все инструменты. */
public interface AiProvider {
    String generate(String systemPrompt, String userPrompt);
}
