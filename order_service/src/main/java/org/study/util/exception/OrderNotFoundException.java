package org.study.util.exception;

import lombok.experimental.StandardException;

/**
 * Исключение, выбрасываемое при отсутствии заказа.
 */
@StandardException
public class OrderNotFoundException extends RuntimeException{
}
