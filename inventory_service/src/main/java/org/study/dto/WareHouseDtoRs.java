package org.study.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.study.entity.util.WarehousStatus;

@Data
@AllArgsConstructor
public class WareHouseDtoRs {
    private String code;
    private String name;
    private String location;
    private WarehousStatus status;
}
