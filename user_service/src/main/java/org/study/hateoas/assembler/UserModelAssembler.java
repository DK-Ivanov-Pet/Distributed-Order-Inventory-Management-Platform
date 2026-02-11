package org.study.hateoas.assembler;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;
import org.study.dto.UserDtoRs;
import org.study.hateoas.link.UserLinkFactory;
import org.study.hateoas.model.UserModel;

@Component
@RequiredArgsConstructor
public class UserModelAssembler implements RepresentationModelAssembler<UserDtoRs, UserModel> {

    private final UserLinkFactory linkFactory;

    public RepresentationModel<?> toOperation() {
        RepresentationModel<?> model = new RepresentationModel<>();

        model.add(linkFactory.create());
        model.add(linkFactory.delete());
        model.add(linkFactory.getById());
        model.add(linkFactory.getAll());

        return model;
    }

    @Override
    public UserModel toModel(UserDtoRs entity) {
        UserModel userModel = new UserModel(entity);

        userModel.add(linkFactory.create());
        userModel.add(linkFactory.delete());
        userModel.add(linkFactory.getById());
        userModel.add(linkFactory.getAll());

        return userModel;
    }

    @Override
    public CollectionModel<UserModel> toCollectionModel(Iterable<? extends UserDtoRs> entities) {
        CollectionModel<UserModel> models = RepresentationModelAssembler.super.toCollectionModel(entities);

        models.add(linkFactory.create());
        models.add(linkFactory.getAll());

        return models;
    }
}
