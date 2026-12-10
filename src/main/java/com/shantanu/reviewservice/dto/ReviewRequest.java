package com.shantanu.reviewservice.dto;

import jakarta.validation.constraints.NotBlank;

public record ReviewRequest(@NotBlank String code) {
}
