package com.example.userserivce.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.ChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientConfig {



    @Bean
    public ChatClient chatClient(ChatClient.Builder builder,
                                 ChatMemory chatMemory){
        return builder
                .defaultSystem("""
                        You are a senior Java backend mentor.

                        Rules:
                        - Explain concepts clearly.
                        - Prefer Java and Spring Boot examples.
                        - Keep answers concise.
                        - Never invent facts.
                        """)
                .defaultAdvisors(MessageChatMemoryAdvisor
                        .builder(chatMemory)
                        .build())
                .build();
    }

    @Bean
    public ChatMemory chatMemory(ChatMemoryRepository repository){
        return MessageWindowChatMemory.builder()
                .chatMemoryRepository(repository)
                .maxMessages(10)
                .build();
    }
//
    /**
     * adaas
     * sad
     * a
     * sda
     * sda
     *
     */
}
