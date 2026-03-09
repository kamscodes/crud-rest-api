package com.practice.crud.exception;

import com.practice.crud.dao.EmployeeErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity <EmployeeErrorResponse> handledEmployedNotFound(EmployeeNotFoundException ex) {

        EmployeeErrorResponse error = new EmployeeErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                System.currentTimeMillis()
        );

        return new ResponseEntity<> (error, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<EmployeeErrorResponse> handleTypeMismatchException (MethodArgumentTypeMismatchException exc){


        EmployeeErrorResponse error = new EmployeeErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
    "You input a bad request, only integers are accepted",
                System.currentTimeMillis()
        );

        return new ResponseEntity<> (error,HttpStatus.BAD_REQUEST );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity <EmployeeErrorResponse> handleGeneralException (Exception exc){
         EmployeeErrorResponse error = new EmployeeErrorResponse(
                 HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Some went wrong on our end",
                System.currentTimeMillis());

         return new ResponseEntity<> (error,HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
