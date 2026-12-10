package com.shantanu.reviewservice.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import com.shantanu.reviewservice.exception.ReviewFailedException;
import com.shantanu.reviewservice.model.Category;
import com.shantanu.reviewservice.model.Finding;
import com.shantanu.reviewservice.model.FindingResponse;
import com.shantanu.reviewservice.model.ReviewResponse;
import com.shantanu.reviewservice.model.ReviewResult;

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
		ReviewResult result = new ReviewResult(List.of(
				new Finding(Category.NULL_POINTER, "Possible null dereference", "Check for null",2)));
		when(chatClient.prompt().user("class Example {}").call().entity(ReviewResult.class)).thenReturn(result);

		ReviewService service = new ReviewService(builder, systemPrompt);

		assertEquals(new ReviewResponse(List.of(
				FindingResponse.from(result.findings().getFirst()))), service.review("class Example {}"));
		verify(builder).defaultSystem(systemPrompt);
		verify(builder).build();
	}

	@Test
	void throwsReviewFailedExceptionWhenResultIsNull() {
		ChatClient.Builder builder = mock(ChatClient.Builder.class);
		ChatClient chatClient = mock(ChatClient.class, RETURNS_DEEP_STUBS);
		Resource systemPrompt = new ClassPathResource("prompts/review-system.txt");

		when(builder.defaultSystem(systemPrompt)).thenReturn(builder);
		when(builder.build()).thenReturn(chatClient);
		when(chatClient.prompt().user("class Example {}").call().entity(ReviewResult.class)).thenReturn(null);

		ReviewService service = new ReviewService(builder, systemPrompt);

		assertThrows(ReviewFailedException.class, () -> service.review("class Example {}"));
	}

	@Test
	void throwsReviewFailedExceptionWhenFindingsAreNull() {
		ChatClient.Builder builder = mock(ChatClient.Builder.class);
		ChatClient chatClient = mock(ChatClient.class, RETURNS_DEEP_STUBS);
		Resource systemPrompt = new ClassPathResource("prompts/review-system.txt");

		when(builder.defaultSystem(systemPrompt)).thenReturn(builder);
		when(builder.build()).thenReturn(chatClient);
		when(chatClient.prompt().user("class Example {}").call().entity(ReviewResult.class))
				.thenReturn(new ReviewResult(null));

		ReviewService service = new ReviewService(builder, systemPrompt);

		assertThrows(ReviewFailedException.class, () -> service.review("class Example {}"));
	}

	@Test
	void throwsReviewFailedExceptionWhenEntityMappingFails() {
		ChatClient.Builder builder = mock(ChatClient.Builder.class);
		ChatClient chatClient = mock(ChatClient.class, RETURNS_DEEP_STUBS);
		Resource systemPrompt = new ClassPathResource("prompts/review-system.txt");

		when(builder.defaultSystem(systemPrompt)).thenReturn(builder);
		when(builder.build()).thenReturn(chatClient);
		when(chatClient.prompt().user("class Example {}").call().entity(ReviewResult.class))
				.thenThrow(new IllegalArgumentException("Invalid structured output"));

		ReviewService service = new ReviewService(builder, systemPrompt);

		assertThrows(ReviewFailedException.class, () -> service.review("class Example {}"));
	}
}
