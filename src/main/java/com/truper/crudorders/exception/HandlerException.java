package com.truper.crudorders.exception;

import com.truper.crudorders.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class HandlerException {

    /**
     * Handler for custom Exception: ResourceNotFoundException
     * @param ex exception
     * @return Response entity with error
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {

        ErrorResponse error = ErrorResponse.builder().
                timestamp(LocalDateTime.now()).
                status(HttpStatus.NOT_FOUND.value()).
                message(ex.getMessage()).
                build();

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    /**
     * Handler for hibernate validations
     * @param ex MethodArgumentNotValidException
     * @return Response entity with errors
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        // Extract field names and error messages
        ex.getBindingResult()
                .getFieldErrors()
                .forEach(error ->
                        errors.put(error.getField(), error.getDefaultMessage())
                );
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handler for custom Exception: UserExistException
     * @param ex exception
     * @return Response entity with error
     */
    @ExceptionHandler(UserExistException.class)
    public ResponseEntity<ErrorResponse> handleUserExistException(UserExistException ex) {

        ErrorResponse error = ErrorResponse.builder().
                timestamp(LocalDateTime.now()).
                status(HttpStatus.CONFLICT.value()).
                message(ex.getMessage()).
                build();

        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }
}
