package org.study.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.study.dto.WareHouseDtoRq;
import org.study.dto.WareHouseDtoRs;
import org.study.entity.Warehouse;

@Mapper(componentModel = "spring")
public interface WarehouseMapper {

    WareHouseDtoRs toDto(Warehouse entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "inventoryItems", ignore = true)
    Warehouse toEntity(WareHouseDtoRq dtoRq);
}
