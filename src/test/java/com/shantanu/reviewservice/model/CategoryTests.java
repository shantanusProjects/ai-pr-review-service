package com.shantanu.reviewservice.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CategoryTests {

	@ParameterizedTest
	@CsvSource({
			"NULL_POINTER, HIGH",
			"ARRAY_INDEX, HIGH",
			"DIVISION_BY_ZERO, HIGH",
			"SQL_INJECTION, HIGH",
			"HARDCODED_SECRET, HIGH",
			"UNSAFE_DESERIALIZATION, HIGH",
			"LOGIC_ERROR, HIGH",
			"STRING_COMPARISON, MEDIUM",
			"RESOURCE_LEAK, MEDIUM",
			"OTHER, LOW"
	})
	void mapsCategoryToSeverity(Category category, Severity expectedSeverity) {
		assertEquals(expectedSeverity, category.severity());
	}
}
