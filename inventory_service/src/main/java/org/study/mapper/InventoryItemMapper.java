package org.study.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.study.dto.InventoryItemDtoRq;
import org.study.dto.InventoryItemDtoRs;
import org.study.entity.InventoryItem;
import org.study.entity.Warehouse;

@Mapper(componentModel = "spring")
public interface InventoryItemMapper {

    InventoryItemDtoRs toDto(InventoryItem entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "reorderThreshold", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(source = "warehouseId", target = "warehouse")
    InventoryItem toEntity(InventoryItemDtoRq dtoRq);

    default Warehouse map(long warehouseId) {
        Warehouse warehouse = new Warehouse();
        warehouse.setId(warehouseId);
        return warehouse;
    }
}
