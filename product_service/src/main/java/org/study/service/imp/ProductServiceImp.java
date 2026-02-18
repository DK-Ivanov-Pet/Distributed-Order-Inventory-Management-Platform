package org.study.service.imp;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.study.dto.ProductDtoRq;
import org.study.dto.ProductDtoRs;
import org.study.entity.Product;
import org.study.mapper.ProductMapper;
import org.study.repository.ProductRepository;
import org.study.service.ProductService;
import org.study.util.exception.ProductNotFoundException;

import java.util.List;

/**
 * Реализация сервисного слоя для управления продуктами.
 * Инкапсулирует бизнес-логику каталога.
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImp implements ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    /**
     * Создаёт новый продукт.
     *
     * @param dtoRq входные данные
     * @return DTO созданного продукта
     */
    @Override
    @Transactional
    public ProductDtoRs create(ProductDtoRq dtoRq) {
        Product product = mapper.toEntity(dtoRq);
        repository.save(product);
        return mapper.toDto(product);
    }

    /**
     * Удаляет продукт.
     *
     * @param id идентификатор
     * @throws ProductNotFoundException если продукт не найден
     */
    @Override
    @Transactional
    public void delete(long id) {
        if (!repository.existsById(id)) {
            throw new ProductNotFoundException();
        }
        repository.deleteById(id);
    }

    /**
     * Возвращает список всех продуктов.
     *
     * @return список DTO
     */
    @Override
    public List<ProductDtoRs> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDto)
                .toList();
    }

    /**
     * Возвращает продукт по id.
     *
     * @param id идентификатор
     * @return сущность Product
     * @throws ProductNotFoundException если не найден
     */
    @Override
    public Product findById(long id) {
        return repository.findById(id)
                .orElseThrow(ProductNotFoundException::new);
    }
}
