package org.study.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.study.entity.InventoryItem;

import java.util.List;
import java.util.Optional;

public interface InventoryItemRepository extends JpaRepository<InventoryItem, Long> {

    Optional<InventoryItem> findFirstByProductId(long productId);

    @Modifying
    @Query("""
        update InventoryItem i
        set i.reservedQuantity = i.reservedQuantity + :quantity
        where i.id = :id
    """)
    int increaseReservedQuantity(@Param("id") long id, @Param("quantity") long quantity);

    @Modifying
    @Query("""
    update InventoryItem i
    set i.reservedQuantity = i.reservedQuantity - :quantity
    where i.id = :id and i.reservedQuantity >= :quantity
    """)
    int safeDecreaseReservedQuantity(@Param("id") long id, @Param("quantity") long quantity);

}
