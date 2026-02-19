package com.example.security.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@AllArgsConstructor
@Getter
public enum MemberException implements BaseError {

    MEMBER_NOT_FOUND(HttpStatus.NOT_FOUND, "member not found"),
    MEMBER_NOT_AUTHORIZED(HttpStatus.UNAUTHORIZED, "member not authorized")
    ;


    final HttpStatus status;
    final String message;
}
