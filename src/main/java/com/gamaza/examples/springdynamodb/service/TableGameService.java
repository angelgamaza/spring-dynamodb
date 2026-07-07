package com.gamaza.examples.springdynamodb.service;

import com.gamaza.examples.springdynamodb.dto.request.TableGamePatchDto;
import com.gamaza.examples.springdynamodb.dto.request.TableGamePostDto;
import com.gamaza.examples.springdynamodb.dto.response.TableGameDto;

import java.util.List;
import java.util.UUID;

/**
 * Service for Table Games
 */
public interface TableGameService {

    /**
     * Save the given {@link TableGamePostDto} in database
     *
     * @param input The {@link TableGamePostDto} to save
     * @return The saved item as a {@link TableGameDto}
     */
    TableGameDto save(TableGamePostDto input);

    /**
     * Find all {@link TableGameDto} in database
     *
     * @return The found {@link List<TableGameDto>}
     */
    List<TableGameDto> findAll();

    /**
     * Find a {@link TableGameDto} by its ID (Partition Key) and name (Sort Key)
     *
     * @param id   The item ID
     * @param name The item name
     * @return The found {@link TableGameDto}
     */
    TableGameDto findOne(UUID id, String name);

    /**
     * Update the {@link TableGameDto} with the given ID (Partition Key) and name (Sort Key)
     *
     * @param id        The item ID
     * @param name      The item name
     * @param patchData The {@link TableGamePatchDto} containing the data to update
     * @return The updated {@link TableGameDto}
     */
    TableGameDto update(UUID id, String name, TableGamePatchDto patchData);

    /**
     * Delete a {@link TableGameDto} by its ID (Partition Key) and name (Sort Key)
     *
     * @param id   The item ID
     * @param name The item name
     * @return The deleted {@link TableGameDto}
     */
    TableGameDto delete(UUID id, String name);

}
