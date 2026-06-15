package com.innovates;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler extends RuntimeException{

    String timestamp = java.time.LocalDateTime.now().toString();
    
    @ExceptionHandler(AgeLessThan18Exception.class)
    public ResponseEntity<?> handleAgeLessThan18Exception(AgeLessThan18Exception ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Message(ex.getMessage(), timestamp));
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<?> handleUserNotFoundException(UserNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new Message(ex.getMessage(), timestamp));
    }

    @ExceptionHandler(ExistedUserException.class)
    public ResponseEntity<?> handleExistedUserException(ExistedUserException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new Message(ex.getMessage(), timestamp));
    }
}
