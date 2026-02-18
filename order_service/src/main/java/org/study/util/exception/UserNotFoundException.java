package org.study.util.exception;

import lombok.experimental.StandardException;

/**
 * Исключение, выбрасываемое при отсутствии пользователя.
 */
@StandardException
public class UserNotFoundException extends RuntimeException {
}
