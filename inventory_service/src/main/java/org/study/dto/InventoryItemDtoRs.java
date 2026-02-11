package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InventoryItemDtoRs {
    private long id;
    private long productId;
    private long quantity;
}
