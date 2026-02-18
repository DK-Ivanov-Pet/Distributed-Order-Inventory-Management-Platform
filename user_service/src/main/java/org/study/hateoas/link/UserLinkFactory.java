package org.study.hateoas.link;

import org.springframework.hateoas.Link;
import org.springframework.stereotype.Component;
import org.study.controller.UserController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

/**
 * Фабрика ссылок для операций с пользователями.
 */
@Component
public class UserLinkFactory {

    /**
     * Ссылка на создание пользователя.
     */
    public Link create() {
        return linkTo(methodOn(UserController.class).create(null)).withRel("create");
    }

    /**
     * Ссылка на получение пользователя по id.
     */
    public Link getById() {
        return linkTo(methodOn(UserController.class).getById(0)).withRel("by_id");
    }

    /**
     * Ссылка на удаление пользователя.
     */
    public Link delete() {
        return linkTo(methodOn(UserController.class).delete(0)).withRel("delete");
    }

    /**
     * Ссылка на получение списка пользователей.
     */
    public Link getAll() {
        return linkTo(methodOn(UserController.class).getAll()).withRel("all");
    }
}
