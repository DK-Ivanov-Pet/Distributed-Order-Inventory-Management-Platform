package org.study.controller.advice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.study.util.exception.ProductNotFoundException;

/**
 * Глобальный обработчик исключений для ProductService.
 * Централизует маппинг доменных исключений в HTTP-ответы.
 */
@Slf4j
@RestControllerAdvice
public class ProductControllerAdvice {

    private static final String PRODUCT_NOT_FOUND_TEXT = "Product with this id not found!";
    private static final String EXCEPTION_TEXT = "There was a server error. We're working to fix it.";

    /**
     * Обрабатывает случай отсутствия продукта.
     *
     * @return HTTP 404
     */
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<String> handleProductNotFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(PRODUCT_NOT_FOUND_TEXT);
    }

    /**
     * Обрабатывает непредвиденные исключения.
     * Логирует ошибку и возвращает HTTP 500.
     *
     * @param e исключение
     * @return HTTP 500
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> exceptionHandler(Exception e) {
        log.error("Exception: {}", e.getMessage(), e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(EXCEPTION_TEXT);
    }
}
