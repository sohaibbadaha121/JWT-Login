package com.Sohaibbadaha.Login.handler;

import lombok.Getter;
import org.springframework.http.HttpStatus;

import static org.springframework.http.HttpStatus.*;

public enum BusinessErorrCode {
    NO_CODE(0, NOT_IMPLEMENTED , "No Code"),
    ACCOUNT_LOCKED(302,FORBIDDEN,"User Account Is Locked"),
    ACCOUNT_DISABLED(303,FORBIDDEN,"User Account Is Disabled"),
    BAD_CREDENTIALS(305,FORBIDDEN,"User Account Is Disabled"),
    INCORRECT_CURRENT_PASSWORD(300,BAD_REQUEST,"Current password is Incorrect"),
    NEW_PASSWORD_DOSE_NOT_MATCH(304,BAD_REQUEST,"Email or Password Is Incorrect"),
    ;
    @Getter
    private final int code;
    @Getter
    private final String description;
    @Getter
    private final HttpStatus httpStatus;

    BusinessErorrCode(int code,  HttpStatus httpStatus ,String description) {
        this.code = code;
        this.httpStatus = httpStatus;
        this.description = description;

    }
}
