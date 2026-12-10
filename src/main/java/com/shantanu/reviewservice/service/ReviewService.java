package com.shantanu.reviewservice.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class ReviewService {

	private final ChatClient chatClient;

	public ReviewService(ChatClient.Builder chatClientBuilder,
			@Value("classpath:prompts/review-system.txt") Resource systemPrompt) {
		this.chatClient = chatClientBuilder.defaultSystem(systemPrompt).build();
	}

	public String review(String code) {
		return this.chatClient.prompt()
				.user(code)
				.call()
				.content();
	}
}
