package com.petclinic.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import jakarta.persistence.EntityNotFoundException;


@RestControllerAdvice
public class PetclinicExceptionHandler {
    private final static Logger logger = LoggerFactory.getLogger(PetclinicExceptionHandler.class);

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Object> handleMissMatchException(MethodArgumentTypeMismatchException ex) {
        logger.error("an error occurred", ex);
        String errorMessage = "Error " + HttpStatus.BAD_REQUEST + ". [Property " +
                ex.getPropertyName() + ", " +
                "value " + ex.getValue() + "] cannot be converted. Required type: " +
                ex.getRequiredType().getSimpleName();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Object> handleEntityNotFoundException(EntityNotFoundException ex) {
        logger.error("an error occurred", ex);
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleException(Exception ex) {
        logger.error("an error occurred", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error on server side, please check logs for more details.");
    }

}
