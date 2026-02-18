package org.study.hateoas.link;

import org.springframework.hateoas.Link;
import org.springframework.stereotype.Component;
import org.study.controller.OrderController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

/**
 * Фабрика ссылок для OrderController.
 * Формирует HATEOAS-ссылки на доступные операции.
 */
@Component
public class OrderLinkFactory {

    /**
     * Ссылка на создание заказа.
     *
     * @return ссылка с rel "create"
     */
    public Link create() {
        return linkTo(methodOn(OrderController.class).create(null)).withRel("create");
    }

    /**
     * Ссылка на отмену заказа.
     *
     * @return ссылка с rel "cancel"
     */
    public Link cancel() {
        return linkTo(methodOn(OrderController.class).cancel(0)).withRel("cancel");
    }

    /**
     * Ссылка на получение заказа по id.
     *
     * @return ссылка с rel "by_id"
     */
    public Link byId() {
        return linkTo(methodOn(OrderController.class).findById(0)).withRel("by_id");
    }

    /**
     * Ссылка на получение всех заказов.
     *
     * @return ссылка с rel "all"
     */
    public Link all() {
        return linkTo(methodOn(OrderController.class).findAll()).withRel("all");
    }
}
