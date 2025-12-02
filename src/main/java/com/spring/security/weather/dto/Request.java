package com.spring.security.weather.dto;

public record Request(
        String type,
        String language,
        String query,
        String unit
) {
}
