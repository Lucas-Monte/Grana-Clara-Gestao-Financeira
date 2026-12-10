package com.granaclara.gestao.infrastructure.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class AjusteLimiteCartaoException extends RuntimeException {
    public AjusteLimiteCartaoException(String message) {
        super(message);
    }
}
