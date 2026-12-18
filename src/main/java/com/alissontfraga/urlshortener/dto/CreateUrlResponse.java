package com.alissontfraga.urlshortener.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record CreateUrlResponse(
    UUID id,
    String url,
    String shortCode,
    OffsetDateTime createdAt,
    OffsetDateTime updatedAt
) {
    
}
