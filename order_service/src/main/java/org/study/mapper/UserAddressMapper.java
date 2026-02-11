package org.study.mapper;

import org.mapstruct.Mapper;
import org.study.dto.UserAddressDto;
import org.study.grpc.user_service.GetUserAddressResponse;

@Mapper(componentModel = "spring")
public interface UserAddressMapper {

    UserAddressDto toDto(GetUserAddressResponse response);
}
