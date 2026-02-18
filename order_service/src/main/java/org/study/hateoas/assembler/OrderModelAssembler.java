package org.study.hateoas.assembler;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;
import org.study.dto.OrderDtoRs;
import org.study.hateoas.link.OrderLinkFactory;
import org.study.hateoas.model.OrderModel;

/**
 * Ассемблер для преобразования OrderDtoRs в HATEOAS-модель.
 * Добавляет ссылки к представлению заказа.
 */
@Component
@RequiredArgsConstructor
public class OrderModelAssembler implements RepresentationModelAssembler<OrderDtoRs, OrderModel> {

    private final OrderLinkFactory linkFactory;

    /**
     * Создает модель операции без данных заказа.
     *
     * @return модель с базовыми ссылками
     */
    public RepresentationModel<?> toOperation() {
        RepresentationModel<?> model = new RepresentationModel();

        model.add(linkFactory.create());
        model.add(linkFactory.cancel());
        model.add(linkFactory.byId());
        model.add(linkFactory.all());

        return model;
    }

    /**
     * Преобразует DTO заказа в HATEOAS-модель.
     *
     * @param entity DTO заказа
     * @return модель заказа с ссылками
     */
    @Override
    public OrderModel toModel(OrderDtoRs entity) {
        OrderModel model = new OrderModel(entity);

        model.add(linkFactory.create());
        model.add(linkFactory.cancel());
        model.add(linkFactory.byId());
        model.add(linkFactory.all());

        return model;
    }

    /**
     * Преобразует коллекцию заказов в HATEOAS-коллекцию.
     *
     * @param entities список заказов
     * @return коллекционная модель с ссылками
     */
    @Override
    public CollectionModel<OrderModel> toCollectionModel(Iterable<? extends OrderDtoRs> entities) {
        CollectionModel<OrderModel> models = RepresentationModelAssembler.super.toCollectionModel(entities);

        models.add(linkFactory.create());
        models.add(linkFactory.all());

        return models;
    }
}
