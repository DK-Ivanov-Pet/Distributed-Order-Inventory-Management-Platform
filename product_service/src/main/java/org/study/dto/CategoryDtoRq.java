package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CategoryDtoRq {
    private String name;
    private String description;
    private boolean isActive;
}
