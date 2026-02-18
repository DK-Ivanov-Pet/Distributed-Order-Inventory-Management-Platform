package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.study.entity.util.WarehousStatus;

/**
 * DTO с данными о складе.
 * Используется для передачи информации клиенту.
 */
@Data
@AllArgsConstructor
public class WareHouseDtoRs {
    private String code;
    private String name;
    private String location;
    private WarehousStatus status;
}
