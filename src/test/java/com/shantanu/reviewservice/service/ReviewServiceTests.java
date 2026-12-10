package com.shantanu.reviewservice.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

class ReviewServiceTests {

	@Test
	void reviewsCodeUsingConfiguredChatClient() {
		ChatClient.Builder builder = mock(ChatClient.Builder.class);
		ChatClient chatClient = mock(ChatClient.class, RETURNS_DEEP_STUBS);
		Resource systemPrompt = new ClassPathResource("prompts/review-system.txt");

		when(builder.defaultSystem(systemPrompt)).thenReturn(builder);
		when(builder.build()).thenReturn(chatClient);
		when(chatClient.prompt().user("class Example {}").call().content()).thenReturn("Looks good.");

		ReviewService service = new ReviewService(builder, systemPrompt);

		assertEquals("Looks good.", service.review("class Example {}"));
		verify(builder).defaultSystem(systemPrompt);
		verify(builder).build();
	}
}
