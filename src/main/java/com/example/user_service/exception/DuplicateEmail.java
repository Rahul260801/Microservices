package com.example.user_service.exception;

public class DuplicateEmail extends RuntimeException{
    public DuplicateEmail(String message){
        super(message);
    }
}

