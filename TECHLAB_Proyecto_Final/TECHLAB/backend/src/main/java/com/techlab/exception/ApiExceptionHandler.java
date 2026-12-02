package com.techlab.exception;

import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(RuntimeException.class)
    ResponseEntity<Map<String, String>> runtime(RuntimeException e) {
        return ResponseEntity.badRequest()
                .body(Map.of("error", e.getMessage() == null ? "Solicitud inválida" : e.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<Map<String, String>> validation(MethodArgumentNotValidException e) {
        return ResponseEntity.badRequest()
                .body(Map.of("error", "Datos inválidos: revise campos obligatorios, precio y stock."));
    }
}
