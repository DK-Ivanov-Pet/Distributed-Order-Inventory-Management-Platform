package org.study.util.exception.web;

import lombok.experimental.StandardException;

/**
 * Исключение выбрасывается,
 * если адрес пользователя не найден.
 */
@StandardException
public class AddressNotFoundException extends RuntimeException{
}
