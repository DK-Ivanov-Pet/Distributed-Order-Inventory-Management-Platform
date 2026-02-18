package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO с данными о позиции склада.
 * Используется для возврата информации клиенту.
 */
@Data
@AllArgsConstructor
public class InventoryItemDtoRs {
    private long id;
    private long productId;
    private long quantity;
}
