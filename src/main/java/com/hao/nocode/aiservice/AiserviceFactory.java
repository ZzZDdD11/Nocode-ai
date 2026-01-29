package com.hao.nocode.aiservice;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class AiserviceFactory {
    private String DEEPSEEK = "deep-seek";

    ChatModel model = OpenAiChatModel.builder()
            .apiKey(System.getenv("DEEPSEEK_API_KEY"))
            .modelName(DEEPSEEK)
            .build();
}
