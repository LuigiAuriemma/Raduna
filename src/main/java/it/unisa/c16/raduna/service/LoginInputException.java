package it.unisa.c16.raduna.service;

import org.springframework.security.authentication.InternalAuthenticationServiceException;

public class LoginInputException extends InternalAuthenticationServiceException {

    private final String errorCode;

    public LoginInputException(String errorCode) {
        super(errorCode);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}
