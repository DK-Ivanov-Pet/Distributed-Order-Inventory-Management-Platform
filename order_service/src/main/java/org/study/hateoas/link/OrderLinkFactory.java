package org.study.hateoas.link;

import org.springframework.hateoas.Link;
import org.springframework.stereotype.Component;
import org.study.controller.OrderController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class OrderLinkFactory {

    public Link create() {
        return linkTo(methodOn(OrderController.class).create(null)).withRel("create");
    }

    public Link cancel() {
        return linkTo(methodOn(OrderController.class).cancel(0)).withRel("cancel");
    }

    public Link byId() {
        return linkTo(methodOn(OrderController.class).findById(0)).withRel("by_id");
    }

    public Link all() {
        return linkTo(methodOn(OrderController.class).findAll()).withRel("all");
    }

}
