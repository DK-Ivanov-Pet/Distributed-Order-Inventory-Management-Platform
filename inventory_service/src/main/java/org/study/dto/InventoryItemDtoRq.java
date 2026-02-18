package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO для создания позиции склада.
 * Содержит данные о товаре, складе и пороге пополнения.
 */
@Data
@AllArgsConstructor
public class InventoryItemDtoRq {
    private long productId;
    private long warehouseId;
    private long totalQuantity;
    private long reorderThreshold;
}
