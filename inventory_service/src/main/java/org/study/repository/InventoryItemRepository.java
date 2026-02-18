package org.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.study.entity.InventoryItem;

import java.util.Optional;

/**
 * Репозиторий для работы с сущностью InventoryItem.
 */
public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {

    /**
     * Возвращает найденную позицию по идентификатору товара.
     *
     * @param productId идентификатор товара
     * @return Optional с найденной позицией
     */
    Optional<InventoryItem> findFirstByProductId(long productId);

    /**
     * Увеличивает зарезервированное количество товара.
     *
     * @param id       идентификатор позиции
     * @param quantity количество для увеличения
     */
    @Modifying
    @Query("""
                update InventoryItem i
                set i.reservedQuantity = i.reservedQuantity + :quantity
                where i.id = :id
            """)
    void increaseReservedQuantity(@Param("id") long id, @Param("quantity") long quantity);

    /**
     * Безопасно уменьшает зарезервированное количество товара.
     * Обновление происходит только если зарезервированного количества достаточно.
     *
     * @param id       идентификатор позиции
     * @param quantity количество для уменьшения
     */
    @Modifying
    @Query("""
            update InventoryItem i
            set i.reservedQuantity = i.reservedQuantity - :quantity
            where i.id = :id and i.reservedQuantity >= :quantity
            """)
    void safeDecreaseReservedQuantity(@Param("id") long id, @Param("quantity") long quantity);
}
