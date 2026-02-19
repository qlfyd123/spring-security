package com.example.security.exception;


import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Getter
public class ApplicationException extends RuntimeException {

    BaseError error;

    public static ApplicationException from(BaseError error) {
        throw new ApplicationException(error);
    }
}
