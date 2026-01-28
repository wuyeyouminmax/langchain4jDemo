package com.aether.demothree.controller;


import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.data.message.AiMessage;
import dev.langchain4j.model.chat.request.ChatRequest;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @Autowired
    private OpenAiChatModel openAiChatModel;


    @PostMapping("/test")
    public String testOpenAI() {
        String prompt = "你将扮演一个情感指导师";
        String question = "你能干什么";
        ChatResponse chatResponse = openAiChatModel.chat(ChatRequest.builder()
                .messages(
                        SystemMessage.from(prompt),
                        AiMessage.from("你好"),
                        UserMessage.from(question)
                )
                .temperature(0.7)

                .build());
        return chatResponse.aiMessage().text();
    }
}