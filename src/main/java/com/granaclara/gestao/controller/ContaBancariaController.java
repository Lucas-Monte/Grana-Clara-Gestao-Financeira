package com.granaclara.gestao.controller;

import com.granaclara.gestao.business.dto.Request.ContaBancariaRequest;
import com.granaclara.gestao.business.dto.Response.ContaBancariaResponse;
import com.granaclara.gestao.business.service.ContaBancariaService;
import com.granaclara.gestao.infrastructure.model.Usuario;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contas-bancarias")
public class ContaBancariaController {

    private final ContaBancariaService contaBancariaService;

    public ContaBancariaController(ContaBancariaService contaBancariaService) {
        this.contaBancariaService = contaBancariaService;
    }

    @PostMapping
    public ResponseEntity<ContaBancariaResponse> criar(@Valid @RequestBody ContaBancariaRequest request,
                                              @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @GetMapping
    public ResponseEntity<List<ContaBancariaResponse>> listar(@AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContaBancariaResponse> buscarPorId(@PathVariable Long id,
                                                    @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContaBancariaResponse> alterar(@PathVariable Long id,
                                                @Valid @RequestBody ContaBancariaRequest request,
                                                @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id,
                                        @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }
}
