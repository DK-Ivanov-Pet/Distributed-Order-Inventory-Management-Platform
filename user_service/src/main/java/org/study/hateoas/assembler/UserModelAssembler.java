package org.study.hateoas.assembler;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;
import org.study.dto.UserDtoRs;
import org.study.hateoas.link.UserLinkFactory;
import org.study.hateoas.model.UserModel;

/**
 * Ассемблер HATEOAS-моделей пользователей.
 */
@Component
@RequiredArgsConstructor
public class UserModelAssembler implements RepresentationModelAssembler<UserDtoRs, UserModel> {

    private final UserLinkFactory linkFactory;

    /**
     * Создаёт модель операции с набором ссылок.
     *
     * @return модель со ссылками
     */
    public RepresentationModel<?> toOperation() {
        RepresentationModel<?> model = new RepresentationModel<>();

        model.add(linkFactory.create());
        model.add(linkFactory.delete());
        model.add(linkFactory.getById());
        model.add(linkFactory.getAll());

        return model;
    }

    /**
     * Преобразует DTO пользователя в модель.
     *
     * @param entity DTO пользователя
     * @return модель пользователя
     */
    @Override
    public UserModel toModel(UserDtoRs entity) {
        UserModel userModel = new UserModel(entity);

        userModel.add(linkFactory.create());
        userModel.add(linkFactory.delete());
        userModel.add(linkFactory.getById());
        userModel.add(linkFactory.getAll());

        return userModel;
    }

    /**
     * Преобразует список DTO в коллекционную модель.
     *
     * @param entities список DTO
     * @return коллекционная модель
     */
    @Override
    public CollectionModel<UserModel> toCollectionModel(Iterable<? extends UserDtoRs> entities) {
        CollectionModel<UserModel> models = RepresentationModelAssembler.super.toCollectionModel(entities);

        models.add(linkFactory.create());
        models.add(linkFactory.getAll());

        return models;
    }
}
