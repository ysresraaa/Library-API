package com.esray.library_api.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, Object>> handleResponseStatusException(ResponseStatusException ex) {
        // Eğer özel kod belirlemediysen varsayılan olarak BAD_REQUEST (400)
        HttpStatus status = HttpStatus.BAD_REQUEST;
        if (ex.getStatusCode() == HttpStatus.NOT_FOUND)
            status = HttpStatus.BAD_REQUEST;

        return ResponseEntity.status(status)
                .body(Map.of(
                        "title", ex.getReason(),
                        "status", status.value()
                ));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneric(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of(
                        "title", "Sunucu hatası oluştu",
                        "status", 500
                ));
    }
}
