package org.study.hateoas.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;
import org.study.dto.UserDtoRs;
import org.study.entity.util.UserRole;

import java.time.Instant;

/**
 * HATEOAS-модель пользователя.
 */
@Getter
@Setter
public class UserModel extends RepresentationModel<UserModel> {

    private long id;
    private String name;
    private UserRole role;
    private Instant createdAt;

    public UserModel(UserDtoRs dto) {
        this.id = dto.getId();
        this.name = dto.getName();
        this.role = dto.getRole();
        this.createdAt = dto.getCreatedAt();
    }
}
