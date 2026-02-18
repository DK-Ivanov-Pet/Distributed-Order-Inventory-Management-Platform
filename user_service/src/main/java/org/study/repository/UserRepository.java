package org.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.study.entity.UserEntity;

/**
 * Репозиторий для управления пользователями.
 */
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    /**
     * Проверяет существование пользователя по id.
     *
     * @param id идентификатор пользователя
     * @return true если пользователь существует
     */
    boolean existsById(Long id);
}
