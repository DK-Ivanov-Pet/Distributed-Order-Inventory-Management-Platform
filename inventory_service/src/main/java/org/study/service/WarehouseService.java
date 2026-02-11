package org.study.service;

import org.study.dto.WareHouseDtoRq;
import org.study.dto.WareHouseDtoRs;
import org.study.entity.InventoryItem;
import org.study.entity.util.WarehousStatus;

import java.util.List;

public interface WarehouseService {

    WareHouseDtoRs create(WareHouseDtoRq dto);

    List<WareHouseDtoRs> findAll();

    List<WareHouseDtoRs> findAllActive();

    void changeStatus(long id, WarehousStatus status);

    void addItem(InventoryItem item, long warehouseId);
}
