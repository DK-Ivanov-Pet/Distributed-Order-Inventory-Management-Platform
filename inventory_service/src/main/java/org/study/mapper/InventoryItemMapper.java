package org.study.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.study.dto.InventoryItemDtoRq;
import org.study.dto.InventoryItemDtoRs;
import org.study.entity.InventoryItem;
import org.study.entity.Warehouse;

/**
 * Маппер для преобразования между сущностью InventoryItem и DTO.
 */
@Mapper(componentModel = "spring")
public interface InventoryItemMapper {

    /**
     * Преобразует сущность складской позиции в DTO.
     *
     * @param entity сущность InventoryItem
     * @return DTO с данными позиции
     */
    InventoryItemDtoRs toDto(InventoryItem entity);

    /**
     * Преобразует DTO в сущность InventoryItem.
     *
     * @param dtoRq DTO с входными данными
     * @return сущность InventoryItem
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "reorderThreshold", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(source = "warehouseId", target = "warehouse")
    InventoryItem toEntity(InventoryItemDtoRq dtoRq);

    /**
     * Создает объект Warehouse по его идентификатору.
     *
     * @param warehouseId идентификатор склада
     * @return объект Warehouse с установленным id
     */
    default Warehouse map(long warehouseId) {
        Warehouse warehouse = new Warehouse();
        warehouse.setId(warehouseId);
        return warehouse;
    }
}
