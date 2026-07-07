package com.gamaza.examples.springdynamodb.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

/**
 * DTO for Table Game POST operations
 */
public record TableGamePostDto(
        UUID id,
        @NotBlank String name,
        @NotBlank String description,
        @NotNull @Min(value = 2) Integer minPlayers,
        @NotNull Integer maxPlayers,
        @NotNull Float price
) {
}
