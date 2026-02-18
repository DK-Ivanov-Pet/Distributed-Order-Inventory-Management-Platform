package org.study.util.exception;

import lombok.experimental.StandardException;

/**
 * Исключение, выбрасываемое при отсутствии продукта.
 */
@StandardException
public class ProductNotFoundException extends RuntimeException {
}
