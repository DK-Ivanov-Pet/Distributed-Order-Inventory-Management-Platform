package org.study.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.study.entity.util.WarehousStatus;

import java.time.Instant;
import java.util.List;

/**
 * Сущность склада.
 * Содержит информацию о складе и связанных складских позициях.
 */
@Entity
@Table(name = "warehouse")
@Getter
@Setter
@NoArgsConstructor
public class Warehouse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String location;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private WarehousStatus status;

    @Column(nullable = false, name = "created_at")
    @CreationTimestamp
    private Instant createdAt;

    @OneToMany(
            mappedBy = "warehouse",
            orphanRemoval = true
    )
    private List<InventoryItem> inventoryItems;

    public Warehouse(String code, String name, String location, WarehousStatus status) {
        this.code = code;
        this.name = name;
        this.location = location;
        this.status = status;
    }

    public Warehouse(String code, String name, String location, WarehousStatus status, List<InventoryItem> inventoryItems) {
        this.code = code;
        this.name = name;
        this.location = location;
        this.status = status;
        this.inventoryItems = inventoryItems;
    }

    public void addInventoryItem(InventoryItem inventoryItem) {
        inventoryItems.add(inventoryItem);
        inventoryItem.setWarehouse(this);
    }

    public void removeInventoryItem(InventoryItem inventoryItem) {
        inventoryItems.remove(inventoryItem);
        inventoryItem.setWarehouse(null);
    }
}
