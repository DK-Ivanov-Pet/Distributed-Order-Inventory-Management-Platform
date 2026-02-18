package org.study.service;

import org.study.dto.UserDtoRq;
import org.study.dto.UserDtoRs;

import java.util.List;

/**
 * Контракт сервиса управления пользователями.
 */
public interface UserService {

    /**
     * Создаёт нового пользователя.
     *
     * @param dto данные пользователя
     * @return созданный пользователь
     */
    UserDtoRs add(UserDtoRq dto);

    /**
     * Удаляет пользователя по id.
     *
     * @param id идентификатор пользователя
     */
    void delete(long id);

    /**
     * Возвращает список всех пользователей.
     *
     * @return список пользователей
     */
    List<UserDtoRs> findAll();

    /**
     * Возвращает пользователя по id.
     *
     * @param id идентификатор пользователя
     * @return пользователь
     */
    UserDtoRs findById(long id);

    /**
     * Проверяет существование пользователя.
     *
     * @param id идентификатор пользователя
     * @return true если существует
     */
    boolean existsById(long id);
}
