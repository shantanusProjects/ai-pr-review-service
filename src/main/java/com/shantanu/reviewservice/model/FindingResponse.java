package com.shantanu.reviewservice.model;

public record FindingResponse(Severity severity, Category category, String problem, String fix,int line) {
    public static FindingResponse from(Finding f) {
        return new FindingResponse(f.category().severity(), f.category(), f.problem(), f.fix(),f.line());
    }
}
