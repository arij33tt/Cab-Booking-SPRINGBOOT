package com.example.tripease.Exceptionhandler;

public class CabNotFoundExeption extends RuntimeException {
    public CabNotFoundExeption(String s) {
        super(s);
    }
}
