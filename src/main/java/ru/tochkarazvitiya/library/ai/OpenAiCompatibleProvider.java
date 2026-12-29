package ru.tochkarazvitiya.library.ai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import java.util.List;
import java.util.Map;

@Component
public class OpenAiCompatibleProvider implements AiProvider {
    private final String apiUrl;
    private final String apiKey;
    private final String model;
    private final RestClient client;

    public OpenAiCompatibleProvider(
        @Value("${app.ai.api-url:}") String apiUrl,
        @Value("${app.ai.api-key:}") String apiKey,
        @Value("${app.ai.model:gpt-4o-mini}") String model
    ) {
        this.apiUrl=apiUrl; this.apiKey=apiKey; this.model=model;
        this.client=RestClient.builder().build();
    }

    @Override public String generate(String systemPrompt, String userPrompt) {
        if (apiKey == null || apiKey.isBlank() || apiUrl == null || apiUrl.isBlank()) {
            throw new IllegalStateException("ИИ ещё не подключён. Добавьте AI_API_KEY и AI_API_URL в переменные окружения.");
        }
        Map<String,Object> body = Map.of(
            "model", model,
            "messages", List.of(
                Map.of("role","system","content",systemPrompt),
                Map.of("role","user","content",userPrompt)
            ),
            "temperature", 0.7
        );
        Map response = client.post().uri(apiUrl).contentType(MediaType.APPLICATION_JSON)
            .header("Authorization", "Bearer " + apiKey).body(body).retrieve().body(Map.class);
        try {
            List choices = (List) response.get("choices");
            Map first = (Map) choices.get(0);
            Map message = (Map) first.get("message");
            return String.valueOf(message.get("content"));
        } catch (Exception ex) {
            throw new IllegalStateException("ИИ вернул ответ в неожиданном формате.", ex);
        }
    }
}
