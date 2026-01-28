package com.aether.demothree;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoThreeApplicationTests {
    @Value("${openai.chat.base-url}")
    private String baseUrl;

    @Value("${openai.chat.model:gpt-4o}")
    private String model;

    @Value("${openai.chat.api-key}")
    private String apiKey;

    @Test
    void contextLoads() {
        System.out.println(baseUrl);
        System.out.println("Hello");
    }

}
