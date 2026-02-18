package org.study.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.study.dto.CategoryDtoRq;
import org.study.dto.ProductAttributeDtoRq;
import org.study.dto.ProductAttributeDtoRs;
import org.study.dto.ProductDtoRq;
import org.study.dto.ProductDtoRs;
import org.study.entity.Category;
import org.study.entity.Product;
import org.study.entity.ProductAttribute;

/**
 * MapStruct-маппер для преобразования
 * DTO <-> Entity.
 */
@Mapper(componentModel = "spring")
public interface ProductMapper {

    /**
     * Преобразует DTO запроса в сущность Product.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Product toEntity(ProductDtoRq dtoRq);

    /**
     * Преобразует DTO атрибута в сущность ProductAttribute.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    ProductAttribute toEntity(ProductAttributeDtoRq dtoRq);

    /**
     * Преобразует DTO категории в сущность Category.
     */
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Category toEntity(CategoryDtoRq dtoRq);

    /**
     * Преобразует сущность Product в DTO ответа.
     */
    ProductDtoRs toDto(Product entity);

    /**
     * Преобразует сущность ProductAttribute в DTO ответа.
     */
    ProductAttributeDtoRs toDto(ProductAttribute entity);
}
