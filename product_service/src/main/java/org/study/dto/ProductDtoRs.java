package org.study.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.study.entity.ProductAttribute;
import org.study.entity.util.Currency;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
public class ProductDtoRs {
    private long id;
    private String name;
    private BigDecimal unitPrice;
    private Currency currency;
    private List<ProductAttributeDtoRs> attributes;
}
