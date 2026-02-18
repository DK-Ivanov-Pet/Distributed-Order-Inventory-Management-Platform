package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.study.entity.util.Currency;
import org.study.entity.util.ProductStatus;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO запроса на создание продукта.
 * Используется на уровне REST API.
 */
@Data
@AllArgsConstructor
public class ProductDtoRq {
    private String code;
    private String name;
    private BigDecimal unitPrice;
    private Currency currency;
    private String description;
    private CategoryDtoRq category;
    private List<ProductAttributeDtoRq> attributes;
    private ProductStatus status;
}
