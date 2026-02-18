package org.study.util.exception;

import lombok.experimental.StandardException;

/**
 * Исключение, выбрасываемое при отсутствии склада.
 */
@StandardException
public class WarehouseNotFoundException extends RuntimeException{
}
