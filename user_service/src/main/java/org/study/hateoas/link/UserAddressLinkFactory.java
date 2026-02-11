package org.study.hateoas.link;

import org.springframework.hateoas.Link;
import org.springframework.stereotype.Component;
import org.study.controller.UserAddressController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class UserAddressLinkFactory {

    public Link create() {
        return linkTo(methodOn(UserAddressController.class).create(null)).withRel("create");
    }

    public Link delete() {
        return linkTo(methodOn(UserAddressController.class).delete(0)).withRel("delete");
    }

    public Link allUserAddresses() {
        return linkTo(methodOn(UserAddressController.class).getAllUserAddressesById(0)).withRel("all_for_user");
    }
}
