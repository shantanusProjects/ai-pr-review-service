package com.shantanu.reviewservice.model;

public enum Category {
    NULL_POINTER(Severity.HIGH),
    ARRAY_INDEX(Severity.HIGH),
    DIVISION_BY_ZERO(Severity.HIGH),
    SQL_INJECTION(Severity.HIGH),
    HARDCODED_SECRET(Severity.HIGH),
    UNSAFE_DESERIALIZATION(Severity.HIGH),
    LOGIC_ERROR(Severity.HIGH),
    STRING_COMPARISON(Severity.MEDIUM),
    RESOURCE_LEAK(Severity.MEDIUM),
    OTHER(Severity.LOW);

    private final Severity severity;

    Category(Severity severity) {
        this.severity = severity;
    }

    public Severity severity() {
        return severity;
    }
}