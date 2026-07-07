package com.gamaza.examples.springdynamodb.service.impl;

import com.gamaza.examples.springdynamodb.dto.request.TableGamePatchDto;
import com.gamaza.examples.springdynamodb.dto.request.TableGamePostDto;
import com.gamaza.examples.springdynamodb.dto.response.TableGameDto;
import com.gamaza.examples.springdynamodb.entity.TableGame;
import com.gamaza.examples.springdynamodb.exception.NotFoundException;
import com.gamaza.examples.springdynamodb.mapper.TableGameMapper;
import com.gamaza.examples.springdynamodb.service.TableGameService;
import io.awspring.cloud.dynamodb.DynamoDbTemplate;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.enhanced.dynamodb.Key;

import java.util.List;
import java.util.UUID;

import static com.gamaza.examples.springdynamodb.constant.EntityConstants.TABLE_GAME_OBJECT;

@Service
public class TableGameServiceImpl implements TableGameService {

    // Injected variables
    private final DynamoDbTemplate template;
    private final TableGameMapper mapper;

    public TableGameServiceImpl(DynamoDbTemplate template, TableGameMapper mapper) {
        this.template = template;
        this.mapper = mapper;
    }

    @Override
    public TableGameDto save(TableGamePostDto input) {
        TableGame savedEntity = template.save(
                mapper.asEntity(input)
        );
        return mapper.asDto(
                this.findByPartitionAndSortKey(
                        UUID.fromString(savedEntity.getId()),
                        savedEntity.getName()
                )
        );
    }

    @Override
    public List<TableGameDto> findAll() {
        return template
                .scanAll(TableGame.class)
                .items()
                .stream()
                .map(mapper::asDto)
                .toList();
    }

    @Override
    public TableGameDto findOne(UUID id, String name) {
        return mapper.asDto(
                this.findByPartitionAndSortKey(id, name)
        );
    }

    @Override
    public TableGameDto update(UUID id, String name, TableGamePatchDto patchData) {
        // Retrieve the entity
        TableGame entity = this.findByPartitionAndSortKey(id, name);
        // Update the entity and return
        TableGame updatedEntity = mapper.asEntity(entity, patchData);
        return mapper.asDto(
                template.update(updatedEntity)
        );
    }

    @Override
    public TableGameDto delete(UUID id, String name) {
        TableGame entity = this.findByPartitionAndSortKey(id, name);
        return mapper.asDto(
                template.delete(entity)
        );
    }

    /**
     * Internal function to search a {@link TableGame} in database by Partition and Sort keys
     *
     * @param partitionKey The item Partition Key (ID)
     * @param sortKey      The item Sort Key (name)
     * @return The found {@link TableGame}
     */
    private TableGame findByPartitionAndSortKey(UUID partitionKey, String sortKey) {
        // Build the DynamoDB key
        Key key = Key.builder()
                .partitionValue(partitionKey.toString())
                .sortValue(sortKey)
                .build();

        // Search in DynamoDB
        TableGame result = template.load(key, TableGame.class);
        if (result != null) {
            return result;
        }
        throw new NotFoundException(TABLE_GAME_OBJECT, String.format("partitionKey=%s, sortKey=%s", partitionKey, sortKey));
    }

}
