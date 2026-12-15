package com.granaclara.gestao.controller;

import com.granaclara.gestao.business.dto.Request.CartaoCreditoRequest;
import com.granaclara.gestao.business.dto.Response.CartaoCreditoResponse;
import com.granaclara.gestao.business.service.CartaoCreditoService;
import com.granaclara.gestao.infrastructure.model.Usuario;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cartoes-credito")
public class CartaoCreditoController {

    private final CartaoCreditoService cartaoCreditoService;

    public CartaoCreditoController(CartaoCreditoService cartaoCreditoService) {
        this.cartaoCreditoService = cartaoCreditoService;
    }

    @PostMapping
    public ResponseEntity<CartaoCreditoResponse> criar(@Valid @RequestBody CartaoCreditoRequest request,
                                              @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @GetMapping
    public ResponseEntity<List<CartaoCreditoResponse>> listar(@AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @GetMapping("/{id}")
    public ResponseEntity<CartaoCreditoResponse> buscarPorId(@PathVariable Long id,
                                                    @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @PutMapping("/{id}")
    public ResponseEntity<CartaoCreditoResponse> alterar(@PathVariable Long id,
                                                @Valid @RequestBody CartaoCreditoRequest request,
                                                @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id,
                                        @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }
}
