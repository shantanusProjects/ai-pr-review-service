package com.shantanu.reviewservice.exception;

public class ReviewFailedException extends RuntimeException {

	public ReviewFailedException(String message) {
		super(message);
	}

	public ReviewFailedException(String message, Throwable cause) {
		super(message, cause);
	}
}
