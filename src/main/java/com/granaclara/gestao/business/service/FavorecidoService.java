package com.granaclara.gestao.business.service;

import com.granaclara.gestao.business.dto.Request.FavorecidoRequest;
import com.granaclara.gestao.business.dto.Response.FavorecidoResponse;
import com.granaclara.gestao.infrastructure.model.Favorecido;
import com.granaclara.gestao.infrastructure.model.Usuario;
import com.granaclara.gestao.infrastructure.repository.FavorecidoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class FavorecidoService {

    private final FavorecidoRepository favorecidoRepository;

    public FavorecidoService(FavorecidoRepository favorecidoRepository) {
        this.favorecidoRepository = favorecidoRepository;
    }

    public FavorecidoResponse criar(FavorecidoRequest request, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public List<FavorecidoResponse> listar(Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public FavorecidoResponse buscarPorId(Long id, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public FavorecidoResponse alterar(Long id, FavorecidoRequest request, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public void remover(Long id, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    private Favorecido buscarEntidade(Long id, Usuario usuario) {
        return favorecidoRepository.findByIdAndUsuario(id, usuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Favorecido não encontrado"));
    }
}
