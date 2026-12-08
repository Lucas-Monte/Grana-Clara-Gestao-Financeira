package com.granaclara.gestao.infrastructure.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class CpfJaExistenteException extends RuntimeException {
    public CpfJaExistenteException() {
        super("Esse CPF já existe");
    }
}
