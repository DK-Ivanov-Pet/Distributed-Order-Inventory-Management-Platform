package org.study.controller.advice;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.study.util.exception.web.AddressNotFoundException;
import org.study.util.exception.web.UserNotFoundException;

@Slf4j
@RestControllerAdvice
public class ControllerAdvice {
    private static final String USER_NOT_FOUND_TEXT = "User with this id not found.";
    private static final String ADDRESS_NOT_FOUND_TEXT = "Address with this id not found.";
    private static final String EXCEPTION_TEXT = "There was a server error. We're working to fix it.";


    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<String> handleUserNotFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(USER_NOT_FOUND_TEXT);
    }

    @ExceptionHandler(AddressNotFoundException.class)
    public ResponseEntity<String> handleAddressNotFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ADDRESS_NOT_FOUND_TEXT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception exception) {
        log.error("Error message: {}", exception.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(EXCEPTION_TEXT);
    }
}
