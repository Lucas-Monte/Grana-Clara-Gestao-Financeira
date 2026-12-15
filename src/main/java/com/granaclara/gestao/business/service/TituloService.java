package com.granaclara.gestao.business.service;

import com.granaclara.gestao.business.dto.Request.TituloRequest;
import com.granaclara.gestao.business.dto.Response.TituloResponse;
import com.granaclara.gestao.infrastructure.model.Titulo;
import com.granaclara.gestao.infrastructure.model.Usuario;
import com.granaclara.gestao.infrastructure.repository.TituloRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class TituloService {

    private final TituloRepository tituloRepository;

    public TituloService(TituloRepository tituloRepository) {
        this.tituloRepository = tituloRepository;
    }

    public TituloResponse criar(TituloRequest request, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public List<TituloResponse> listar(Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public TituloResponse buscarPorId(Long id, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public TituloResponse alterar(Long id, TituloRequest request, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public void remover(Long id, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    private Titulo buscarEntidade(Long id, Usuario usuario) {
        return tituloRepository.findByIdAndUsuario(id, usuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Título não encontrado"));
    }
}
