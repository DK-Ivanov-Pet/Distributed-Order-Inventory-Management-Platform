package org.study.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.study.dto.ProductDtoRq;
import org.study.dto.ProductDtoRs;
import org.study.service.ProductService;

import java.util.List;

/**
 * REST-контроллер управления продуктами.
 * Предоставляет API для создания, удаления и получения списка продуктов.
 */
@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    /**
     * Создаёт новый продукт.
     *
     * @param dtoRq входные данные продукта
     * @return созданный продукт
     */
    @PostMapping
    public ResponseEntity<ProductDtoRs> create(@RequestBody ProductDtoRq dtoRq) {
        ProductDtoRs dtoRs = productService.create(dtoRq);

        return ResponseEntity.status(HttpStatus.CREATED).body(dtoRs);
    }

    /**
     * Удаляет продукт по идентификатору.
     *
     * @param id идентификатор продукта
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Возвращает список всех продуктов.
     *
     * @return список продуктов
     */
    @GetMapping
    public ResponseEntity<List<ProductDtoRs>> getAll() {
        List<ProductDtoRs> all = productService.findAll();
        return ResponseEntity.ok(all);
    }
}
