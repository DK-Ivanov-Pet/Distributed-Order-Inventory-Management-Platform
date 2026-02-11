package org.study.service;

import org.study.dto.InventoryItemDtoRq;
import org.study.dto.InventoryItemDtoRs;
import org.study.entity.InventoryItem;

import java.util.List;

public interface InventoryItemService {

    InventoryItemDtoRs create(InventoryItemDtoRq dto);

    List<InventoryItemDtoRs> findAll();

    InventoryItem findByProductId(long id);

    void reserveItem(long id, long count);

    void cancelReservation(long id, long count);
}
