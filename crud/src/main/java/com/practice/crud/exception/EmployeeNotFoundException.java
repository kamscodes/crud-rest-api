package com.practice.crud.exception;

public class EmployeeNotFoundException extends RuntimeException {
    public EmployeeNotFoundException(String message) {
        super(message);
    }

    public EmployeeNotFoundException (int id){
        super("Did not find employee with id: " + id);
    }
}
