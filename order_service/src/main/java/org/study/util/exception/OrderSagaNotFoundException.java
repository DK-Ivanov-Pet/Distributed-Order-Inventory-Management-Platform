package org.study.util.exception;

import lombok.experimental.StandardException;

/**
 * Исключение, выбрасываемое при отсутствии саги заказа.
 */
@StandardException
public class OrderSagaNotFoundException extends RuntimeException{
}
