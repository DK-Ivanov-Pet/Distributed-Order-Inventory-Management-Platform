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

@RestController
@RequestMapping("/item")
@RequiredArgsConstructor
public class InventoryItemController {

    private final InventoryItemService inventoryItemService;

    @PostMapping
    public ResponseEntity<InventoryItemDtoRs> createItem(@RequestBody InventoryItemDtoRq dtoRq) {
        InventoryItemDtoRs dtoRs = inventoryItemService.create(dtoRq);
        return ResponseEntity.ok(dtoRs);
    }

    @GetMapping
    public ResponseEntity<List<InventoryItemDtoRs>> getAll() {
        List<InventoryItemDtoRs> all = inventoryItemService.findAll();
        return ResponseEntity.ok(all);
    }
}
