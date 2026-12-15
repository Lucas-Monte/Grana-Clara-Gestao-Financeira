package com.granaclara.gestao.controller;

import com.granaclara.gestao.business.dto.Request.FavorecidoRequest;
import com.granaclara.gestao.business.dto.Response.FavorecidoResponse;
import com.granaclara.gestao.business.service.FavorecidoService;
import com.granaclara.gestao.infrastructure.model.Usuario;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/favorecidos")
public class FavorecidoController {

    private final FavorecidoService favorecidoService;

    public FavorecidoController(FavorecidoService favorecidoService) {
        this.favorecidoService = favorecidoService;
    }

    @PostMapping
    public ResponseEntity<FavorecidoResponse> criar(@Valid @RequestBody FavorecidoRequest request,
                                              @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @GetMapping
    public ResponseEntity<List<FavorecidoResponse>> listar(@AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @GetMapping("/{id}")
    public ResponseEntity<FavorecidoResponse> buscarPorId(@PathVariable Long id,
                                                    @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @PutMapping("/{id}")
    public ResponseEntity<FavorecidoResponse> alterar(@PathVariable Long id,
                                                @Valid @RequestBody FavorecidoRequest request,
                                                @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id,
                                        @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }
}
