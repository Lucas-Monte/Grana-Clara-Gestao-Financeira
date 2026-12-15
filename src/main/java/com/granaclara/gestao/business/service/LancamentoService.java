package com.granaclara.gestao.business.service;

import com.granaclara.gestao.business.dto.Request.LancamentoRequest;
import com.granaclara.gestao.business.dto.Response.LancamentoResponse;
import com.granaclara.gestao.infrastructure.model.Lancamento;
import com.granaclara.gestao.infrastructure.model.Usuario;
import com.granaclara.gestao.infrastructure.repository.LancamentoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class LancamentoService {

    private final LancamentoRepository lancamentoRepository;

    public LancamentoService(LancamentoRepository lancamentoRepository) {
        this.lancamentoRepository = lancamentoRepository;
    }

    public LancamentoResponse criar(LancamentoRequest request, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public List<LancamentoResponse> listar(Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public LancamentoResponse buscarPorId(Long id, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public LancamentoResponse alterar(Long id, LancamentoRequest request, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public void remover(Long id, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    private Lancamento buscarEntidade(Long id, Usuario usuario) {
        return lancamentoRepository.findByIdAndUsuario(id, usuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lançamento não encontrado"));
    }
}
