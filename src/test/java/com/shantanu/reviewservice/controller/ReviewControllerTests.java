package com.shantanu.reviewservice.controller;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.shantanu.reviewservice.exception.ApiExceptionHandler;
import com.shantanu.reviewservice.service.ReviewService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

class ReviewControllerTests {

	private ReviewService reviewService;
	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		this.reviewService = mock(ReviewService.class);
		this.mockMvc = MockMvcBuilders.standaloneSetup(new ReviewController(this.reviewService))
				.setControllerAdvice(new ApiExceptionHandler())
				.build();
	}

	@Test
	void returnsReviewForValidCode() throws Exception {
		when(this.reviewService.review("class Example {}")).thenReturn("Looks good.");

		this.mockMvc.perform(post("/api/review")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"code":"class Example {}"}
						"""))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.review").value("Looks good."));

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
}
