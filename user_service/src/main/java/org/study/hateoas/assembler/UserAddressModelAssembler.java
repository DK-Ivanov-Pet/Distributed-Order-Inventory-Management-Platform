package org.study.hateoas.assembler;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;
import org.study.dto.UserAddressDtoRs;
import org.study.hateoas.link.UserAddressLinkFactory;
import org.study.hateoas.model.UserAddressModel;

@Component
@RequiredArgsConstructor
public class UserAddressModelAssembler implements RepresentationModelAssembler<UserAddressDtoRs, UserAddressModel> {

    private final UserAddressLinkFactory linkFactory;

    public RepresentationModel<?> toOperation() {
        RepresentationModel<?> model = new RepresentationModel();

        model.add(linkFactory.create());
        model.add(linkFactory.delete());
        model.add(linkFactory.allUserAddresses());

        return model;
    }

    public UserAddressModel toModel(UserAddressDtoRs entity) {
        UserAddressModel model = new UserAddressModel(entity);

        model.add(linkFactory.create());
        model.add(linkFactory.delete());
        model.add(linkFactory.allUserAddresses());

        return model;
    }

    @Override
    public CollectionModel<UserAddressModel> toCollectionModel(Iterable<? extends UserAddressDtoRs> entities) {
        CollectionModel<UserAddressModel> models = RepresentationModelAssembler.super.toCollectionModel(entities);

        models.add(linkFactory.create());
        models.add(linkFactory.delete());
        models.add(linkFactory.allUserAddresses());

        return models;
    }
}
