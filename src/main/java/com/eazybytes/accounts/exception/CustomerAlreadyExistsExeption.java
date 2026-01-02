package com.eazybytes.accounts.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class CustomerAlreadyExistsExeption extends RuntimeException{

    public CustomerAlreadyExistsExeption(String message){
        super(message);
    }
}
