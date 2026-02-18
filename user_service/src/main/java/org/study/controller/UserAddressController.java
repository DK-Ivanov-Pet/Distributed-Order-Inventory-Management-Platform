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
import org.study.dto.UserAddressDtoRq;
import org.study.dto.UserAddressDtoRs;
import org.study.hateoas.assembler.UserAddressModelAssembler;
import org.study.hateoas.model.UserAddressModel;
import org.study.service.UserAddressService;

import java.util.List;

/**
 * REST-контроллер управления адресами пользователей.
 */
@RestController
@RequestMapping("/address")
@RequiredArgsConstructor
public class UserAddressController {

    private final UserAddressService service;
    private final UserAddressModelAssembler assembler;

    /**
     * Добавляет новый адрес пользователю.
     *
     * @param dto входные данные адреса
     * @return созданный адрес
     */
    @PostMapping
    public ResponseEntity<UserAddressModel> create(@RequestBody UserAddressDtoRq dto) {
        UserAddressDtoRs dtoRs = service.add(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(assembler.toModel(dtoRs));
    }

    /**
     * Удаляет адрес по идентификатору.
     *
     * @param id идентификатор адреса
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<RepresentationModel<?>> delete(@PathVariable long id) {
        service.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(assembler.toOperation());
    }

    /**
     * Возвращает список адресов пользователя.
     *
     * @param id идентификатор пользователя
     * @return список адресов
     */
    @GetMapping("/{id}")
    public ResponseEntity<CollectionModel<UserAddressModel>> getAllUserAddressesById(@PathVariable long id) {
        List<UserAddressDtoRs> addresses = service.getAllByUserId(id);
        return ResponseEntity.ok(assembler.toCollectionModel(addresses));
    }
}
