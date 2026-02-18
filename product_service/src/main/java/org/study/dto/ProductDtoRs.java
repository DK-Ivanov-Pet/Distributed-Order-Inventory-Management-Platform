package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.study.entity.util.Currency;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO ответа продукта.
 * Используется для возврата клиенту.
 */
@Data
@AllArgsConstructor
public class ProductDtoRs {
    private long id;
    private String name;
    private BigDecimal unitPrice;
    private Currency currency;
    private List<ProductAttributeDtoRs> attributes;
}
