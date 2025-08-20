package com.example.splitpay.account;

public class CannotOpenException extends RuntimeException {
    public CannotOpenException(String message) {
        super(message);
    }
}
