package ru.tochkarazvitiya.service;

import org.springframework.stereotype.Service;
import ru.tochkarazvitiya.library.ai.AiProvider;
import ru.tochkarazvitiya.library.prompts.PromptFactory;
import ru.tochkarazvitiya.library.validation.GenerationInput;

@Service
public class AiGenerationService {
    private final AiProvider ai;
    private final PromptFactory prompts;
    public AiGenerationService(AiProvider ai, PromptFactory prompts) { this.ai=ai; this.prompts=prompts; }
    public String generate(String type, GenerationInput input) {
        return ai.generate(prompts.systemPrompt(type), prompts.userPrompt(input));
    }
}
