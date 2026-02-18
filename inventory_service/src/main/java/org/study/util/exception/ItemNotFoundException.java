package org.study.util.exception;

import lombok.experimental.StandardException;

/**
 * Исключение, выбрасываемое при отсутствии складской позиции.
 */
@StandardException
public class ItemNotFoundException extends RuntimeException{
}
