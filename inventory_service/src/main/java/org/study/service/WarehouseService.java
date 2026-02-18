package org.study.service;

import org.study.dto.WareHouseDtoRq;
import org.study.dto.WareHouseDtoRs;
import org.study.entity.InventoryItem;
import org.study.entity.util.WarehousStatus;

import java.util.List;

/**
 * Сервис для работы со складами.
 */
public interface WarehouseService {

    /**
     * Создает новый склад.
     *
     * @param dto входные данные
     * @return созданный склад
     */
    WareHouseDtoRs create(WareHouseDtoRq dto);

    /**
     * Возвращает список всех складов.
     *
     * @return список складов
     */
    List<WareHouseDtoRs> findAll();

    /**
     * Возвращает список активных складов.
     *
     * @return список активных складов
     */
    List<WareHouseDtoRs> findAllActive();

    /**
     * Изменяет статус склада.
     *
     * @param id идентификатор склада
     * @param status новый статус
     */
    void changeStatus(long id, WarehousStatus status);

    /**
     * Добавляет позицию на склад.
     *
     * @param item позиция склада
     * @param warehouseId идентификатор склада
     */
    void addItem(InventoryItem item, long warehouseId);
}
