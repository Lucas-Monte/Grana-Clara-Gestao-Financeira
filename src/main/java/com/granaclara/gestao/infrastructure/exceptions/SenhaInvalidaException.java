package com.granaclara.gestao.infrastructure.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class SenhaInvalidaException extends RuntimeException {
    public SenhaInvalidaException() {
        super("Senha fora do padrão. Ela deve conter no mínimo 8 caracteres, 1 simbolo (!@#$%&*?) e um número");
    }
}
