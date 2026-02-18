package org.study.mapper;

import org.mapstruct.Mapper;
import org.study.dto.UserDtoRq;
import org.study.dto.UserDtoRs;
import org.study.entity.UserEntity;

/**
 * Mapper для преобразования пользователя
 * между DTO и сущностью.
 */
@Mapper(componentModel = "spring")
public interface UserMapper {

    /**
     * Преобразует DTO запроса в сущность пользователя.
     *
     * @param user DTO запроса
     * @return сущность UserEntity
     */
    UserEntity toEntity(UserDtoRq user);

    /**
     * Преобразует сущность пользователя в DTO ответа.
     *
     * @param entity сущность пользователя
     * @return DTO пользователя
     */
    UserDtoRs toDtoRs(UserEntity entity);
}
