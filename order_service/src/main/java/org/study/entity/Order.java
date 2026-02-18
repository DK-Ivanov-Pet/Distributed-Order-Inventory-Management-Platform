package org.study.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.study.entity.util.Currency;
import org.study.entity.util.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * Сущность заказа.
 * Хранит информацию о клиенте, статусе и позициях заказа.
 */
@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    @Column(name = "customer_id", nullable = false)
    private long customerId;

    @Column(name = "total_amount", nullable = false)
    private BigDecimal totalAmount;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Currency currency;

    @OneToMany(mappedBy = "order", orphanRemoval = true, cascade = CascadeType.ALL)
    private List<OrderItem> items;

    @Column(name = "cancellation_reason", nullable = true)
    private String cancellationReason;

    @Column(name = "cancelled_at", nullable = true)
    private Instant cancelledAt;

    @Column(name = "created_at", nullable = false)
    @CreationTimestamp
    private Instant createdAt;

    @Column(name = "updated_at")
    @UpdateTimestamp
    private Instant updatedAt;

    public Order(OrderStatus status, long customerId, BigDecimal totalAmount, Currency currency, List<OrderItem> items) {
        this.status = status;
        this.customerId = customerId;
        this.totalAmount = totalAmount;
        this.currency = currency;
        this.items = items;
    }

    /**
     * Устанавливает причину отмены заказа.
     * Также фиксирует время отмены.
     *
     * @param cancellationReason причина отмены
     */
    public void setCancellationReason(String cancellationReason) {
        this.cancellationReason = cancellationReason;
        if (cancelledAt == null) {
            this.cancelledAt = Instant.now();
        }
    }
    /**
     * Устанавливает список позиций заказа.
     *
     * @param items список позиций
     */
    public void setItems(List<OrderItem> items) {
        items.forEach(this::addItem);
    }

    /**
     * Добавляет позицию к заказу.
     *
     * @param item позиция заказа
     */
    public void addItem(OrderItem item) {
        if (this.items == null) {
            this.items = new ArrayList<>();
        }
        this.items.add(item);
        item.setOrder(this);
    }

    /**
     * Удаляет позицию из заказа.
     *
     * @param item позиция заказа
     */
    public void removeItem(OrderItem item) {
        this.items.remove(item);
        item.setOrder(null);
    }
}
