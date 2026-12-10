package com.shantanu.reviewservice.service;

import com.shantanu.reviewservice.exception.ReviewFailedException;
import com.shantanu.reviewservice.model.FindingResponse;
import com.shantanu.reviewservice.model.ReviewResponse;
import com.shantanu.reviewservice.model.ReviewResult;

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

	public ReviewResponse review(String code) {
		try {
			ReviewResult result = this.chatClient.prompt()
					.user(code)
					.call()
					.entity(ReviewResult.class);

			if (result == null || result.findings() == null) {
				throw new ReviewFailedException("The review result was incomplete");
			}

			return new ReviewResponse(result.findings().stream()
					.map(FindingResponse::from)
					.toList());
		}
		catch (ReviewFailedException exception) {
			throw exception;
		}
		catch (RuntimeException exception) {
			throw new ReviewFailedException("Failed to generate a review", exception);
		}
	}
}
