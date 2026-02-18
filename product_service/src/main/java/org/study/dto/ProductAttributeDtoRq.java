package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.study.entity.util.DataType;

/**
 * DTO запроса атрибута продукта.
 */
@Data
@AllArgsConstructor
public class ProductAttributeDtoRq {
    private String name;
    private String displayName;
    private DataType dataType;
}
