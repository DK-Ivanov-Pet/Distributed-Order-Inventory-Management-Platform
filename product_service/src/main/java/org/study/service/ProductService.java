package org.study.service;

import org.study.dto.ProductDtoRq;
import org.study.dto.ProductDtoRs;
import org.study.entity.Product;

import java.util.List;

/**
 * Сервис управления продуктами.
 */
public interface ProductService {

    ProductDtoRs create(ProductDtoRq dtoRq);

    void delete(long id);

    List<ProductDtoRs> findAll();

    Product findById(long id);
}
