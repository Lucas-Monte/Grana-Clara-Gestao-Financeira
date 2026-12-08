package com.granaclara.gestao.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teste")
public class TesteUsuarioController {
    @GetMapping
    public String teste() {
        return "Se está vendo é porque deu certo";
    }
}
