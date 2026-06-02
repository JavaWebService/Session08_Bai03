package com.example.paymentgateway.exception;

public class SecurityBusinessException extends RuntimeException {

    public SecurityBusinessException(String message) {
        super(message);
    }
}