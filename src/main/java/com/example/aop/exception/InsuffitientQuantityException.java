package com.example.aop.exception;

public class InsuffitientQuantityException extends RuntimeException {
    public InsuffitientQuantityException(String message) {
        super(message);
    }
}
