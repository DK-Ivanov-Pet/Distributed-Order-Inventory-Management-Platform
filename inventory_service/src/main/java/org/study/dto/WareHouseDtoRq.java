package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.study.entity.util.WarehousStatus;

/**
 * DTO для создания склада.
 * Содержит основные параметры склада.
 */
@Data
@AllArgsConstructor
public class WareHouseDtoRq {
    private String code;
    private String name;
    private String location;
    private WarehousStatus status;
}
