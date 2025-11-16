package com.example.demo.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.stereotype.Service;

@Service

public class AiServiceImpl implements AiService {

	private final ChatClient chatClient;
	public AiServiceImpl(ChatClient.Builder builder) {
        this.chatClient=builder.build();
	}
	

    @Override
    public String ask(String message) {

        Prompt prompt = new Prompt(message);

        return chatClient
                .prompt(prompt)
                .call()         
                .content();    
    }
}
