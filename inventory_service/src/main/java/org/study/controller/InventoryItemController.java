package org.study.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.study.dto.InventoryItemDtoRq;
import org.study.dto.InventoryItemDtoRs;
import org.study.service.InventoryItemService;

import java.util.List;

/**
 * REST-контроллер для управления складскими остатками товаров.
 * Обрабатывает запросы на создание и получение позиций склада.
 */
@RestController
@RequestMapping("/item")
@RequiredArgsConstructor
public class InventoryItemController {

    private final InventoryItemService inventoryItemService;

    /**
     * Создает новую запись об остатке товара на складе.
     *
     * @param dtoRq данные для создания позиции склада
     * @return созданная позиция склада
     */
    @PostMapping
    public ResponseEntity<InventoryItemDtoRs> createItem(@RequestBody InventoryItemDtoRq dtoRq) {
        InventoryItemDtoRs dtoRs = inventoryItemService.create(dtoRq);
        return ResponseEntity.ok(dtoRs);
    }

    /**
     * Возвращает список всех складских позиций.
     *
     * @return список всех позиций склада
     */
    @GetMapping
    public ResponseEntity<List<InventoryItemDtoRs>> getAll() {
        List<InventoryItemDtoRs> all = inventoryItemService.findAll();
        return ResponseEntity.ok(all);
    }
}
