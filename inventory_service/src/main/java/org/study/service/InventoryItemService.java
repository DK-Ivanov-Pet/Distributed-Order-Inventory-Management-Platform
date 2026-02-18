package org.study.service;

import org.study.dto.InventoryItemDtoRq;
import org.study.dto.InventoryItemDtoRs;
import org.study.entity.InventoryItem;

import java.util.List;

/**
 * Сервис для работы со складскими позициями.
 */
public interface InventoryItemService {

    /**
     * Создает новую позицию склада.
     *
     * @param dto входные данные
     * @return созданная позиция
     */
    InventoryItemDtoRs create(InventoryItemDtoRq dto);

    /**
     * Возвращает список всех позиций.
     *
     * @return список позиций
     */
    List<InventoryItemDtoRs> findAll();

    /**
     * Находит позицию по идентификатору товара.
     *
     * @param id идентификатор товара
     * @return сущность InventoryItem
     */
    InventoryItem findByProductId(long id);

    /**
     * Увеличивает зарезервированное количество товара.
     *
     * @param id идентификатор позиции
     * @param count количество для резервирования
     */
    void reserveItem(long id, long count);

    /**
     * Уменьшает зарезервированное количество товара.
     *
     * @param id идентификатор позиции
     * @param count количество для отмены резерва
     */
    void cancelReservation(long id, long count);
}
