package org.study.mapper;

import org.mapstruct.Mapper;
import org.study.dto.UserAddressDto;
import org.study.grpc.user_service.GetUserAddressResponse;

/**
 * Маппер для преобразования ответа User Service в DTO адреса.
 */
@Mapper(componentModel = "spring")
public interface UserAddressMapper {

    /**
     * Преобразует gRPC-ответ с адресом пользователя в DTO.
     *
     * @param response ответ User Service
     * @return DTO адреса пользователя
     */
    UserAddressDto toDto(GetUserAddressResponse response);
}
