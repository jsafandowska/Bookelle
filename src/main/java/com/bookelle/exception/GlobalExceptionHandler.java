package com.bookelle.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;


@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({PersonNotFoundException.class,
            PersonNotFoundException.class})
    public ResponseEntity<ErrorDto> handleNotFound(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorDto(List.of(ex.getMessage())));
    }

    @ExceptionHandler(UserLockedException.class)
    public ResponseEntity<ErrorDto> handleUserLocked(UserLockedException ex) {
        return ResponseEntity.status(HttpStatus.LOCKED).body(new ErrorDto(List.of(ex.getMessage())));
    }

    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public ResponseEntity<ErrorDto> handleOptimisticLock() {
        String genericMessage = "Optimistic Locking";
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ErrorDto(List.of(genericMessage)));
    }

    public record ErrorDto(List<String> messages) {
    }
}

