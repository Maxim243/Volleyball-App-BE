package com.dev.volleyball_app.exception.advice;

import com.dev.volleyball_app.exception.NoChampionshipAvailableException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoChampionshipAvailableException.class)
    public ResponseEntity<String> handleNoChampionshipException(NoChampionshipAvailableException ex) {
        return ResponseEntity.status(ex.getExceptionType().getStatusCode()).body(ex.getMessage());
    }
}
