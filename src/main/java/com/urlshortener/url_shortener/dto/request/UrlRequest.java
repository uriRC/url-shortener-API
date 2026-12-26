package com.urlshortener.url_shortener.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

public record UrlRequest(
        @NotBlank(message = "URL cannot be empty")
        @URL(message = "Invalid URL format")
        @Size(max = 768, message = "URL must not exceed 768 characters")
        String url
) {}