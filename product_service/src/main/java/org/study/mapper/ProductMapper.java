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

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Product toEntity(ProductDtoRq dtoRq);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    ProductAttribute toEntity(ProductAttributeDtoRq dtoRq);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    Category toEntity(CategoryDtoRq dtoRq);

    ProductDtoRs toDto(Product entity);

    ProductAttributeDtoRs toDto(ProductAttribute entity);

}
