package org.study.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.study.dto.WareHouseDtoRq;
import org.study.dto.WareHouseDtoRs;
import org.study.entity.Warehouse;

/**
 * Маппер для преобразования между сущностью Warehouse и DTO.
 */
@Mapper(componentModel = "spring")
public interface WarehouseMapper {

    /**
     * Преобразует сущность склада в DTO.
     *
     * @param entity сущность Warehouse
     * @return DTO склада
     */
    WareHouseDtoRs toDto(Warehouse entity);

    /**
     * Преобразует DTO в сущность склада.
     *
     * @param dtoRq DTO с входными данными
     * @return сущность Warehouse
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "inventoryItems", ignore = true)
    Warehouse toEntity(WareHouseDtoRq dtoRq);
}
