package com.start.crud.common.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    // Generic
    SUCCESS(200, "Success"),
    BAD_REQUEST(400, "Bad request"),
    UNAUTHORIZED(401, "Unauthorized"),
    FORBIDDEN(403, "Forbidden"),
    NOT_FOUND(404, "Not found"),
    INTERNAL_ERROR(500, "Internal server error"),

    // User
    USER_NOT_FOUND(1001, "User not found"),
    USER_ALREADY_EXISTS(1002, "User already exists"),
    USER_INACTIVE(1003, "User is inactive"),

    // Customer
    CUSTOMER_NOT_FOUND(2001, "Customer not found"),
    CUSTOMER_ALREADY_EXISTS(2002, "Customer already exists");

    private final int code;
    private final String message;
}
