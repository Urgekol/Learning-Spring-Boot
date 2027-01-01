package com.urgekol.code_module1_Introduction.Global_Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestControllerAdvice                                   // Watches all controllers for exceptions
public class GlobalExceptionHandler
{
    // ID not found
    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<String> handleNotFound(EmployeeNotFoundException ex)
    {
        String message = ex.getMessage();               // The message we wrote in the exception

        HttpStatus status = HttpStatus.NOT_FOUND;       // 404

        return new ResponseEntity<>(message, status);   // What to say + which code
    }

    // Validation failed
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidation(MethodArgumentNotValidException ex)
    {
        BindingResult result = ex.getBindingResult();       // Result of the checking

        List<FieldError> errors = result.getFieldErrors();  // List of wrong fields

        String message = "";                                // Start with empty text

        for (FieldError error : errors)                     // One wrong field at a time
        {
            String field = error.getField();                // Example: role

            String reason = error.getDefaultMessage();      // Example: Role must be USER or ADMIN

            message = message + field + " : " + reason + "\n";
        }

        HttpStatus status = HttpStatus.BAD_REQUEST;         // 400

        return new ResponseEntity<>(message, status);
    }
}