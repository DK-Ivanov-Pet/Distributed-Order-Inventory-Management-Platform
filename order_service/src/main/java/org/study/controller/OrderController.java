package org.study.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.study.dto.OrderDtoRq;
import org.study.dto.OrderDtoRs;
import org.study.hateoas.assembler.OrderModelAssembler;
import org.study.hateoas.model.OrderModel;
import org.study.service.OrderApplicationService;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderApplicationService orderApplicationService;
    private final OrderModelAssembler assembler;

    @PostMapping
    public ResponseEntity<OrderModel> create(@RequestBody OrderDtoRq dto) {
        OrderDtoRs orderDtoRs = orderApplicationService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(assembler.toModel(orderDtoRs));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<RepresentationModel<?>> cancel(@PathVariable long id) {
        orderApplicationService.cancelById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(assembler.toOperation());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderModel> findById(@PathVariable long id) {
        OrderDtoRs dtoRs = orderApplicationService.findById(id);
        return ResponseEntity.ok(assembler.toModel(dtoRs));
    }

    @GetMapping
    public ResponseEntity<CollectionModel<OrderModel>> findAll() {
        List<OrderDtoRs> allOrders = orderApplicationService.findAll();
        return ResponseEntity.ok(assembler.toCollectionModel(allOrders));
    }
}
