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
import org.study.dto.UserDtoRq;
import org.study.hateoas.assembler.UserModelAssembler;
import org.study.hateoas.model.UserModel;
import org.study.service.UserService;

/**
 * REST-контроллер управления пользователями.
 */
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService service;
    private final UserModelAssembler assembler;

    /**
     * Создаёт нового пользователя.
     *
     * @param dtoRq входные данные пользователя
     * @return созданный пользователь
     */
    @PostMapping()
    public ResponseEntity<UserModel> create(@RequestBody UserDtoRq dtoRq) {
        return ResponseEntity.status(HttpStatus.CREATED).body(assembler.toModel(service.add(dtoRq)));
    }

    /**
     * Удаляет пользователя.
     *
     * @param id идентификатор пользователя
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<RepresentationModel<?>> delete(@PathVariable long id) {
        service.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(assembler.toOperation());
    }

    /**
     * Возвращает пользователя по идентификатору.
     *
     * @param id идентификатор пользователя
     * @return пользователь
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserModel> getById(@PathVariable long id) {
        return ResponseEntity.ok(assembler.toModel(service.findById(id)));
    }

    /**
     * Возвращает список всех пользователей.
     *
     * @return список пользователей
     */
    @GetMapping
    public ResponseEntity<CollectionModel<UserModel>> getAll() {
        return ResponseEntity.ok(assembler.toCollectionModel(service.findAll()));
    }
}
