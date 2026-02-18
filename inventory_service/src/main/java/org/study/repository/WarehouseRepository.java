package org.study.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.study.entity.Warehouse;
import org.study.entity.util.WarehousStatus;

import java.util.List;

/**
 * Репозиторий для работы с сущностью Warehouse.
 */
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {

    /**
     * Возвращает список складов по статусу.
     *
     * @param status статус склада
     * @return список складов
     */
    List<Warehouse> findAllByStatus(WarehousStatus status);

    /**
     * Обновляет статус склада по его идентификатору.
     *
     * @param id идентификатор склада
     * @param status новый статус
     * @return количество обновленных строк
     */
    @Modifying
    @Transactional
    @Query("UPDATE Warehouse w SET w.status = :status WHERE w.id = :id")
    int updateStatusById(@Param("id") long id, @Param("status") WarehousStatus status);
}
