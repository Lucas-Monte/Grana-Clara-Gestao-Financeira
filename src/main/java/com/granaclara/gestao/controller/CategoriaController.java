package com.granaclara.gestao.controller;

import com.granaclara.gestao.business.dto.Request.CategoriaRequest;
import com.granaclara.gestao.business.dto.Response.CategoriaResponse;
import com.granaclara.gestao.business.service.CategoriaService;
import com.granaclara.gestao.infrastructure.model.Usuario;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @PostMapping
    public ResponseEntity<CategoriaResponse> criar(@Valid @RequestBody CategoriaRequest request,
                                              @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @GetMapping
    public ResponseEntity<List<CategoriaResponse>> listar(@AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponse> buscarPorId(@PathVariable Long id,
                                                    @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaResponse> alterar(@PathVariable Long id,
                                                @Valid @RequestBody CategoriaRequest request,
                                                @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id,
                                        @AuthenticationPrincipal Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }
}
