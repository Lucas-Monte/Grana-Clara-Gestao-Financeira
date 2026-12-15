package com.granaclara.gestao.controller;

import com.granaclara.gestao.business.dto.Request.TituloRequest;
import com.granaclara.gestao.business.dto.Response.TituloResponse;
import com.granaclara.gestao.business.service.TituloService;
import com.granaclara.gestao.infrastructure.model.Usuario;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/titulos")
public class TituloController {

    private final TituloService tituloService;

    public TituloController(TituloService tituloService) {
        this.tituloService = tituloService;
    }

    @PostMapping
    public ResponseEntity<TituloResponse> criar(@Valid @RequestBody TituloRequest request,
                                              @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @GetMapping
    public ResponseEntity<List<TituloResponse>> listar(@AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @GetMapping("/{id}")
    public ResponseEntity<TituloResponse> buscarPorId(@PathVariable Long id,
                                                    @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @PutMapping("/{id}")
    public ResponseEntity<TituloResponse> alterar(@PathVariable Long id,
                                                @Valid @RequestBody TituloRequest request,
                                                @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id,
                                        @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }
}
