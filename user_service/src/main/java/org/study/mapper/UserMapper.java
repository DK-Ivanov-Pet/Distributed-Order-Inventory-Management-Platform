package org.study.mapper;

import org.mapstruct.Mapper;
import org.study.dto.UserDtoRq;
import org.study.dto.UserDtoRs;
import org.study.entity.UserEntity;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserEntity toEntity(UserDtoRq user);

    UserDtoRq toDtoRq(UserEntity entity);

    UserDtoRs toDtoRs(UserEntity entity);
}
