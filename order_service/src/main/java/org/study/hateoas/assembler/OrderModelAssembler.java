package org.study.hateoas.assembler;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;
import org.study.dto.OrderDtoRs;
import org.study.hateoas.link.OrderLinkFactory;
import org.study.hateoas.model.OrderModel;

@Component
@RequiredArgsConstructor
public class OrderModelAssembler implements RepresentationModelAssembler<OrderDtoRs, OrderModel> {

    private final OrderLinkFactory linkFactory;

    public RepresentationModel<?> toOperation() {
        RepresentationModel<?> model = new RepresentationModel();

        model.add(linkFactory.create());
        model.add(linkFactory.cancel());
        model.add(linkFactory.byId());
        model.add(linkFactory.all());

        return model;
    }

    @Override
    public OrderModel toModel(OrderDtoRs entity) {
        OrderModel model = new OrderModel(entity);

        model.add(linkFactory.create());
        model.add(linkFactory.cancel());
        model.add(linkFactory.byId());
        model.add(linkFactory.all());

        return model;
    }

    @Override
    public CollectionModel<OrderModel> toCollectionModel(Iterable<? extends OrderDtoRs> entities) {
        CollectionModel<OrderModel> models = RepresentationModelAssembler.super.toCollectionModel(entities);

        models.add(linkFactory.create());
        models.add(linkFactory.all());

        return models;
    }
}
