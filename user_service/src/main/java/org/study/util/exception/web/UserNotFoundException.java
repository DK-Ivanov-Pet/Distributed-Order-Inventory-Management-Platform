package org.study.util.exception.web;

import lombok.experimental.StandardException;

/**
 * Исключение выбрасывается,
 * если пользователь не найден.
 */
@StandardException
public class UserNotFoundException extends RuntimeException {
}
