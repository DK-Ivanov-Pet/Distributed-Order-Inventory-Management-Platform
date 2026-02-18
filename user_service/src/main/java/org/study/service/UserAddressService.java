package org.study.service;

import org.study.dto.UserAddressDtoRq;
import org.study.dto.UserAddressDtoRs;

import java.util.List;

/**
 * Контракт сервиса управления адресами пользователей.
 */
public interface UserAddressService {

    /**
     * Добавляет адрес пользователю.
     *
     * @param dto данные адреса
     * @return созданный адрес
     */
    UserAddressDtoRs add(UserAddressDtoRq dto);

    /**
     * Удаляет адрес по id.
     *
     * @param id идентификатор адреса
     */
    void delete(long id);

    /**
     * Возвращает список адресов пользователя.
     *
     * @param id идентификатор пользователя
     * @return список адресов
     */
    List<UserAddressDtoRs> getAllByUserId(long id);

    /**
     * Возвращает адрес пользователя по умолчанию.
     *
     * @param id идентификатор пользователя
     * @return адрес
     */
    UserAddressDtoRs getDefaultAddressByUserId(long id);
}
