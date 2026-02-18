package org.study.hateoas.link;

import org.springframework.hateoas.Link;
import org.springframework.stereotype.Component;
import org.study.controller.UserAddressController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

/**
 * Фабрика ссылок для операций с адресами пользователей.
 */
@Component
public class UserAddressLinkFactory {

    /**
     * Ссылка на создание адреса.
     */
    public Link create() {
        return linkTo(methodOn(UserAddressController.class).create(null)).withRel("create");
    }

    /**
     * Ссылка на удаление адреса.
     */
    public Link delete() {
        return linkTo(methodOn(UserAddressController.class).delete(0)).withRel("delete");
    }

    /**
     * Ссылка на получение всех адресов пользователя.
     */
    public Link allUserAddresses() {
        return linkTo(methodOn(UserAddressController.class).getAllUserAddressesById(0)).withRel("all_for_user");
    }
}
