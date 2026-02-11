package org.study.hateoas.link;

import org.springframework.hateoas.Link;
import org.springframework.stereotype.Component;
import org.study.controller.UserController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class UserLinkFactory {

    public Link create() {
        return linkTo(methodOn(UserController.class).create(null)).withRel("create");
    }

    public Link getById() {
        return linkTo(methodOn(UserController.class).getById(0)).withRel("by_id");
    }

    public Link delete() {
        return linkTo(methodOn(UserController.class).delete(0)).withRel("delete");
    }

    public Link getAll() {
        return linkTo(methodOn(UserController.class).getAll()).withRel("all");
    }

}
