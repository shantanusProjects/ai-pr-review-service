package com.shantanu.reviewservice.exception;

public class ReviewFailedException extends RuntimeException {

	public ReviewFailedException(String message) {
		log.error("Review generation failed", message);
		super(message);
	}

	public ReviewFailedException(String message, Throwable cause) {
		super(message, cause);
	}
}
