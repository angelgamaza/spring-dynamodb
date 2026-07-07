package com.gamaza.examples.springdynamodb.dto.request;

import org.openapitools.jackson.nullable.JsonNullable;

/**
 * DTO for Table Game PATCH operations
 */
public record TableGamePatchDto(
        JsonNullable<String> name,
        JsonNullable<String> descritpion,
        JsonNullable<Integer> minPlayers,
        JsonNullable<Integer> maxPlayers,
        JsonNullable<Float> price
) {
}
