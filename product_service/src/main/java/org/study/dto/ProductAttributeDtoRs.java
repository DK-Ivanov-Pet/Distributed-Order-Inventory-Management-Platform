package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO ответа атрибута продукта.
 */
@Data
@AllArgsConstructor
public class ProductAttributeDtoRs {
    private String displayName;
}
