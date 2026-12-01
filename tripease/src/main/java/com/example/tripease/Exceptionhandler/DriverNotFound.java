package com.example.tripease.Exceptionhandler;

public class DriverNotFound extends RuntimeException {
    public DriverNotFound(String s) {
        super(s);
    }
}
