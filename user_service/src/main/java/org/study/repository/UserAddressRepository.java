package org.study.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.study.entity.UserAddress;

import java.util.List;
import java.util.Optional;

/**
 * Репозиторий для управления адресами пользователей.
 */
public interface UserAddressRepository extends JpaRepository<UserAddress, Long> {

    /**
     * Возвращает все адреса пользователя.
     *
     * @param userId идентификатор пользователя
     * @return список адресов
     */
    List<UserAddress> findAllByUser_Id(long userId);

    /**
     * Проверяет существование адреса по id.
     *
     * @param id идентификатор адреса
     * @return true если существует
     */
    boolean existsById(Long id);

    /**
     * Сбрасывает признак адреса по умолчанию
     * для всех адресов пользователя.
     *
     * @param userId идентификатор пользователя
     */
    @Modifying
    @Transactional(value = Transactional.TxType.REQUIRED)
    @Query("UPDATE UserAddress ua SET ua.isDefault = false WHERE ua.user.id = :userId")
    void resetDefaultByUserId(@Param("userId") long userId);

    /**
     * Возвращает адрес по умолчанию для пользователя.
     *
     * @param userId идентификатор пользователя
     * @return Optional с адресом
     */
    Optional<UserAddress> findFirstByUserIdAndIsDefaultTrue(long userId);
}
