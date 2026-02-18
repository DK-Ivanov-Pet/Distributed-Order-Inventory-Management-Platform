package org.study.util.exception;

import lombok.experimental.StandardException;

/**
 * Исключение, выбрасываемое при невозможности резервирования товара.
 */
@StandardException
public class OutOfItemException extends RuntimeException{
}
