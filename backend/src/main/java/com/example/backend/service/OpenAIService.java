package com.example.backend.service;

import com.theokanning.openai.service.OpenAiService;
import com.theokanning.openai.completion.chat.*;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class OpenAIService {

    @Value("${openai.api.key}")
    private String apiKey;

    public Map<String,Object> analyzeResume(String resumeText, String jobDescription){

        OpenAiService service = new OpenAiService(apiKey);

        String prompt = "Analyze this resume for ATS optimization.\n\n" +
                "Resume:\n" + resumeText +
                "\n\nJob Description:\n" + jobDescription +
                "\n\nReturn JSON with fields:\n" +
                "atsScore, tone, content, structure, skills, suggestions";

        ChatMessage userMessage = new ChatMessage("user", prompt);

        ChatCompletionRequest request = ChatCompletionRequest.builder()
                .model("gpt-4o-mini")
                .messages(Arrays.asList(userMessage))
                .maxTokens(500)
                .build();

        ChatCompletionResult result = service.createChatCompletion(request);

        String response = result.getChoices().get(0).getMessage().getContent();

        Map<String,Object> map = new HashMap<>();
        map.put("aiAnalysis", response);

        return map;
    }
}