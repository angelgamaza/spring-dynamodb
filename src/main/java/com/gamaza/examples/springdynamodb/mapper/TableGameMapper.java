package com.gamaza.examples.springdynamodb.mapper;

import com.gamaza.examples.springdynamodb.dto.request.TableGamePatchDto;
import com.gamaza.examples.springdynamodb.dto.request.TableGamePostDto;
import com.gamaza.examples.springdynamodb.dto.response.TableGameDto;
import com.gamaza.examples.springdynamodb.entity.TableGame;
import com.gamaza.examples.springdynamodb.mapper.base.JsonNullableMapper;
import org.mapstruct.*;

import java.util.UUID;

import static org.mapstruct.MappingConstants.ComponentModel.SPRING;

/**
 * Mapper for Table Game
 */
@Mapper(
        componentModel = SPRING,
        uses = JsonNullableMapper.class,
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        typeConversionPolicy = ReportingPolicy.IGNORE
)
public interface TableGameMapper {

    @Mapping(source = "id", target = "id", qualifiedByName = "uuidGeneration")
    TableGame asEntity(TableGamePostDto source);

    @InheritConfiguration
    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS, nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    TableGame asEntity(@MappingTarget TableGame target, TableGamePatchDto source);

    TableGameDto asDto(TableGame source);

    @Named("uuidGeneration")
    default String uuidGeneration(UUID id) {
        return id != null ? id.toString() : UUID.randomUUID().toString();
    }

}
