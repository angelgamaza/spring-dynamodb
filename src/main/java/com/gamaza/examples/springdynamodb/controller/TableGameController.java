package com.gamaza.examples.springdynamodb.controller;

import com.gamaza.examples.springdynamodb.dto.request.TableGamePatchDto;
import com.gamaza.examples.springdynamodb.dto.request.TableGamePostDto;
import com.gamaza.examples.springdynamodb.dto.response.TableGameDto;
import com.gamaza.examples.springdynamodb.service.TableGameService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.OK;

@RestController
@RequestMapping(value = "/v1/table/game")
public class TableGameController {

    // Injected variables
    private final TableGameService service;

    public TableGameController(TableGameService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(CREATED)
    public TableGameDto save(@RequestBody @Valid TableGamePostDto input) {
        return service.save(input);
    }

    @GetMapping
    @ResponseStatus(OK)
    public List<TableGameDto> findAll() {
        return service.findAll();
    }

    @ResponseStatus(OK)
    @GetMapping(value = "/{id}/{name}")
    public TableGameDto findOne(@PathVariable UUID id, @PathVariable String name) {
        return service.findOne(id, name);
    }

    @ResponseStatus(OK)
    @PatchMapping(value = "/{id}/{name}")
    public TableGameDto update(@PathVariable UUID id, @PathVariable String name, @RequestBody @Valid TableGamePatchDto patchData) {
        return service.update(id, name, patchData);
    }

    @ResponseStatus(OK)
    @DeleteMapping(value = "/{id}/{name}")
    public TableGameDto delete(@PathVariable UUID id, @PathVariable String name) {
        return service.delete(id, name);
    }

}
