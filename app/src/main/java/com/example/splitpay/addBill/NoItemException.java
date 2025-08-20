package com.example.splitpay.addBill;

public class NoItemException extends RuntimeException {
    public NoItemException(String message) {
        super(message);
    }
}
