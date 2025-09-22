package com.learning.student_management.exception;

public class ApiException extends RuntimeException {
    public ApiException(String message) {
        super(message);
    }
}
