package com.shantanu.reviewservice.model;

public record Finding(Category category, String problem, String fix,int line) {}
