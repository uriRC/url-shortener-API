package com.urlshortener.url_shortener.dto.response;

import java.time.LocalDateTime;

public record UrlResponse(
        String url,
        String shortCode,
        int timesAccessed,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        LocalDateTime lastAccessedAt
){}
