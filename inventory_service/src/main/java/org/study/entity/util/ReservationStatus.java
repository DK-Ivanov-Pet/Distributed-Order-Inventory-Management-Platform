package org.study.entity.util;

/**
 * Статусы резервирования товара.
 */
public enum ReservationStatus {

    /** Резерв создан, но не подтвержден. */
    PENDING,

    /** Резерв подтвержден. */
    CONFIRMED,

    /** Резерв освобожден. */
    RELEASED,

    /** Резерв отменен. */
    CANCELLED;
}
