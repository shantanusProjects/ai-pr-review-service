package com.shantanu.reviewservice.controller;

import com.shantanu.reviewservice.dto.ReviewRequest;
import com.shantanu.reviewservice.dto.ReviewResponse;
import com.shantanu.reviewservice.service.ReviewService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ReviewController {

	private final ReviewService reviewService;

	public ReviewController(ReviewService reviewService) {
		this.reviewService = reviewService;
	}

	@PostMapping("/review")
	public ReviewResponse review(@Valid @RequestBody ReviewRequest request) {
		return new ReviewResponse(reviewService.review(request.code()));
	}
}
