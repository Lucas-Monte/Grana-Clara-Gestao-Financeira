package com.granaclara.gestao.infrastructure.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class EmailJaExistenteException extends RuntimeException {
    public EmailJaExistenteException() {
        super("Esse e-mail já existe");
    }
}
