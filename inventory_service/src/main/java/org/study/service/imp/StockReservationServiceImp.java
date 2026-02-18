package org.study.service.imp;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.study.entity.InventoryItem;
import org.study.entity.StockReservation;
import org.study.entity.util.ReservationStatus;
import org.study.repository.StockReservationRepository;
import org.study.service.InventoryItemService;
import org.study.service.StockReservationService;

import java.util.List;

/**
 * Реализация сервиса StockReservationService.
 */
@Service
@RequiredArgsConstructor
public class StockReservationServiceImp implements StockReservationService {

    private final StockReservationRepository repository;
    private final InventoryItemService inventoryItemService;


    /**
     * Резервирует товар для заказа.
     * Создает запись резерва и обновляет количество.
     */
    @Override
    @Transactional
    public boolean reserveItem(long orderId, long productId, long reserveQuantity) {
        InventoryItem item = inventoryItemService.findByProductId(productId);

        StockReservation reservation = new StockReservation(
                item,
                orderId,
                reserveQuantity,
                ReservationStatus.PENDING
        );
        repository.save(reservation);

        long realQuantity = item.getTotalQuantity() - item.getReservedQuantity();
        long reorderThreshold = item.getReorderThreshold();

        if (realQuantity < reserveQuantity) {
            reservation.setStatus(ReservationStatus.RELEASED);
            repository.save(reservation);
            return false;
        }

        reservation.setStatus(ReservationStatus.CONFIRMED);
        repository.save(reservation);

        if (reorderThreshold <= realQuantity - reserveQuantity) {
            //Todo: Kafka публикует событие для supplier_service.
        }

        inventoryItemService.reserveItem(productId, reserveQuantity);

        return true;
    }

    /**
     * Отменяет все резервы по заказу и освобождает зарезервированное количество.
     */
    @Override
    @Transactional
    public void cancelAllReservationByOrderId(long orderId) {
        List<StockReservation> reservations = repository.findAllByOrderId(orderId);

        reservations.stream()
                .peek(
                        reservation -> inventoryItemService.cancelReservation(
                                reservation.getInventoryItem().getId(),
                                reservation.getQuantity()
                        )
                )
                .peek(reservation -> reservation.setStatus(ReservationStatus.CANCELLED))
                .forEach(repository::save);
    }
}
