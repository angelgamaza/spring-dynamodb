package com.gamaza.examples.springdynamodb.dto.response;

import java.time.Instant;
import java.util.UUID;

/**
 * DTO for Table Game
 */
public record TableGameDto(
        UUID id,
        String name,
        String description,
        Integer minPlayers,
        Integer maxPlayers,
        Float price,
        Instant createdAt,
        Instant updatedAt
) {
}
