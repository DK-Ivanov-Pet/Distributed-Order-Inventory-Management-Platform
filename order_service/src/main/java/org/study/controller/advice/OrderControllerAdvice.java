package org.study.controller.advice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.study.util.exception.OrderNotFoundException;
import org.study.util.exception.OrderSagaNotFoundException;
import org.study.util.exception.OutOfItemException;
import org.study.util.exception.UserNotFoundException;

@Slf4j
@RestControllerAdvice
public class OrderControllerAdvice {

    private static final String ORDER_NOT_FOUND = "Order with not found!";
    private static final String ORDER_SAGA_NOT_FOUND = "Exception with transactional compensation!";
    private static final String OUT_OF_ITEM = "One of the items in your order is out of stock!";
    private static final String USER_NOT_FOUND = "User not found!";
    private static final String EXCEPTION_MESSAGE = "There was a server error. We're working to fix it.";


    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<String> handelOrderNotFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ORDER_NOT_FOUND);
    }

    @ExceptionHandler(OrderSagaNotFoundException.class)
    public ResponseEntity<String> handleOrderSagaNotFound() {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ORDER_SAGA_NOT_FOUND);
    }

    @ExceptionHandler(OutOfItemException.class)
    public ResponseEntity<String> handleOutOfItem() {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(OUT_OF_ITEM);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> handleUserNotFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(USER_NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleOtherException(Exception e) {
        log.error("Exception: {}", e.getMessage(), e);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(EXCEPTION_MESSAGE);
    }
}
