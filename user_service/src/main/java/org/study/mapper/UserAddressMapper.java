package org.study.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.study.dto.UserAddressDtoRq;
import org.study.dto.UserAddressDtoRs;
import org.study.entity.UserAddress;
import org.study.entity.UserEntity;

/**
 * Mapper для преобразования DTO адреса пользователя
 * в сущность и обратно.
 */
@Mapper(componentModel = "spring")
public interface UserAddressMapper {

    /**
     * Преобразует DTO запроса в сущность адреса.
     * Поле userId маппится в объект UserEntity.
     *
     * @param dto входной DTO
     * @return сущность UserAddress
     */
    @Mapping(source = "userId", target = "user")
    UserAddress toEntity(UserAddressDtoRq dto);

    /**
     * Преобразует сущность адреса в DTO ответа.
     *
     * @param address сущность адреса
     * @return DTO адреса
     */
    @Mapping(source = "user.id", target = "userId")
    UserAddressDtoRs toDto(UserAddress address);

    /**
     * Вспомогательный метод для создания UserEntity
     * по идентификатору пользователя.
     *
     * @param userId идентификатор пользователя
     * @return UserEntity с установленным id
     */
    default UserEntity map(long userId) {
        UserEntity user = new UserEntity();
        user.setId(userId);
        return user;
    }
}
