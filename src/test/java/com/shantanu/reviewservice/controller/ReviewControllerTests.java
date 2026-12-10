package com.shantanu.reviewservice.controller;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.shantanu.reviewservice.exception.ReviewFailedException;
import com.shantanu.reviewservice.model.Category;
import com.shantanu.reviewservice.model.FindingResponse;
import com.shantanu.reviewservice.model.ReviewResponse;
import com.shantanu.reviewservice.model.Severity;
import com.shantanu.reviewservice.service.ReviewService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

@WebMvcTest(ReviewController.class)
class ReviewControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private ReviewService reviewService;

	@Test
	void returnsReviewForValidCode() throws Exception {
		ReviewResponse response = new ReviewResponse(List.of(
				new FindingResponse(Severity.HIGH, Category.NULL_POINTER,
						"Possible null dereference", "Check for null",2)));
		when(this.reviewService.review("class Example {}")).thenReturn(response);

		this.mockMvc.perform(post("/api/review")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"code":"class Example {}"}
						"""))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.findings[0].problem").value("Possible null dereference"));

		verify(this.reviewService).review("class Example {}");
	}

	@Test
	void rejectsBlankCode() throws Exception {
		this.mockMvc.perform(post("/api/review")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"code":" "}
						"""))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.message").value("code: must not be blank"));
	}

	@Test
	void returnsBadGatewayWhenReviewFails() throws Exception {
		when(this.reviewService.review("class Example {}"))
				.thenThrow(new ReviewFailedException("Failed to generate a review"));

		this.mockMvc.perform(post("/api/review")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"code":"class Example {}"}
						"""))
				.andExpect(status().isBadGateway())
				.andExpect(jsonPath("$.message").value("Failed to generate a review"));
	}
}
