package com.example.spring_ai_support_assistant.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
import org.springframework.ai.vectorstore.SearchRequest;
@Service
public class SupportAssistantService {

    private final ChatClient chatClient;

    public SupportAssistantService(ChatClient.Builder chatClientBuilder,
                                   VectorStore vectorStore) {

        this.chatClient = chatClientBuilder
                .defaultSystem("""
                        You are a production support assistant.
                        Answer using the provided runbook context.
                        Give practical step-by-step troubleshooting guidance.
                        If the runbook context does not contain enough information, say that clearly.
                        """)
                .defaultAdvisors(QuestionAnswerAdvisor.builder(vectorStore).searchRequest(SearchRequest.builder()
                        .topK(1)
                        .build()).build())
                .build();
    }

    public String ask(String question) {
        return chatClient.prompt()
                .user(question)
                .call()
                .content();
    }
}