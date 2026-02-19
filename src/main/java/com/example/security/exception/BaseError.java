package com.example.security.exception;

import org.springframework.http.HttpStatus;

public interface BaseError {

    String getMessage();

    HttpStatus getStatus();
}
