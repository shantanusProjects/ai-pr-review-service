package com.shantanu.reviewservice.model;

import java.util.List;

public record ReviewResponse(List<FindingResponse> findings) {}
