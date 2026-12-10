package com.shantanu.reviewservice.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FindingResponseTests {

	@Test
	void mapsFindingToResponse() {
		Finding finding = new Finding(Category.SQL_INJECTION,
				"User input is interpolated into SQL", "Use a parameterized query", 42);

		FindingResponse response = FindingResponse.from(finding);

		assertEquals(new FindingResponse(Severity.HIGH, Category.SQL_INJECTION,
				"User input is interpolated into SQL", "Use a parameterized query", 42), response);
	}
}
