package org.study.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.study.dto.UserAddressDtoRq;
import org.study.dto.UserAddressDtoRs;
import org.study.entity.UserAddress;
import org.study.entity.UserEntity;

@Mapper(componentModel = "spring")
public interface UserAddressMapper {

    @Mapping(source = "userId", target = "user")
    UserAddress toEntity(UserAddressDtoRq dto);

    @Mapping(source = "user.id", target = "userId")
    UserAddressDtoRs toDto(UserAddress address);


    default UserEntity map(long userId) {
        UserEntity user = new UserEntity();
        user.setId(userId);
        return user;
    }
}
