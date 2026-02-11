package org.study.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.study.dto.WareHouseDtoRq;
import org.study.dto.WareHouseDtoRs;
import org.study.entity.util.WarehousStatus;
import org.study.service.WarehouseService;

import java.util.List;

@RestController
@RequestMapping("/warehouses")
@RequiredArgsConstructor
public class WarehouseController {

    private final WarehouseService warehouseService;

    @PostMapping
    public ResponseEntity<WareHouseDtoRs> create(@RequestBody WareHouseDtoRq dtoRq) {
        WareHouseDtoRs dtoRs = warehouseService.create(dtoRq);
        return ResponseEntity.status(HttpStatus.CREATED).body(dtoRs);
    }

    @GetMapping
    public ResponseEntity<List<WareHouseDtoRs>> getAll() {
        List<WareHouseDtoRs> all = warehouseService.findAll();
        return ResponseEntity.ok(all);
    }

    @GetMapping("/active")
    public ResponseEntity<List<WareHouseDtoRs>> getAllActive() {
        List<WareHouseDtoRs> allActive = warehouseService.findAllActive();
        return ResponseEntity.ok(allActive);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Void> changeStatus(@PathVariable long id, @RequestBody WarehousStatus status) {
        warehouseService.changeStatus(id, status);
        return ResponseEntity.ok().build();
    }
}
