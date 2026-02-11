package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.study.entity.Warehouse;

@Data
@AllArgsConstructor
public class InventoryItemDtoRq {
    private long productId;
    private long warehouseId;
    private long totalQuantity;
    private long reorderThreshold;
}
