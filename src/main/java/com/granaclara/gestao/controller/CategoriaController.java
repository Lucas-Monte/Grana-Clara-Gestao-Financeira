package com.granaclara.gestao.controller;

import com.granaclara.gestao.business.dto.Request.CategoriaRequest;
import com.granaclara.gestao.business.dto.Response.CategoriaResponse;
import com.granaclara.gestao.business.service.CategoriaService;
import com.granaclara.gestao.infrastructure.model.Usuario;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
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
        CategoriaResponse response = categoriaService.criar(request, usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<CategoriaResponse>> listar(@AuthenticationPrincipal Usuario usuario) {
        return ResponseEntity.ok(categoriaService.listar(usuario));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoriaResponse> buscarPorId(@PathVariable Long id,
                                                        @AuthenticationPrincipal Usuario usuario) {
        return ResponseEntity.ok(categoriaService.buscarPorId(id, usuario));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaResponse> alterar(@PathVariable Long id,
                                                    @Valid @RequestBody CategoriaRequest request,
                                                    @AuthenticationPrincipal Usuario usuario) {
        return ResponseEntity.ok(categoriaService.alterar(id, request, usuario));
    }

    @PatchMapping("/{id}/desativar")
    public ResponseEntity<Void> desativar(@PathVariable Long id,
                                          @AuthenticationPrincipal Usuario usuario) {
        categoriaService.desativar(id, usuario);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/ativar")
    public ResponseEntity<Void> ativar(@PathVariable Long id,
                                       @AuthenticationPrincipal Usuario usuario) {
        categoriaService.ativar(id, usuario);
        return ResponseEntity.noContent().build();
    }
}
