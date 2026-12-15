package com.granaclara.gestao.business.service;

import com.granaclara.gestao.business.dto.Request.ContaBancariaRequest;
import com.granaclara.gestao.business.dto.Response.ContaBancariaResponse;
import com.granaclara.gestao.infrastructure.model.ContaBancaria;
import com.granaclara.gestao.infrastructure.model.Usuario;
import com.granaclara.gestao.infrastructure.repository.ContaBancariaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ContaBancariaService {

    private final ContaBancariaRepository contaBancariaRepository;

    public ContaBancariaService(ContaBancariaRepository contaBancariaRepository) {
        this.contaBancariaRepository = contaBancariaRepository;
    }

    public ContaBancariaResponse criar(ContaBancariaRequest request, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public List<ContaBancariaResponse> listar(Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public ContaBancariaResponse buscarPorId(Long id, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public ContaBancariaResponse alterar(Long id, ContaBancariaRequest request, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public void remover(Long id, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    private ContaBancaria buscarEntidade(Long id, Usuario usuario) {
        return contaBancariaRepository.findByIdAndUsuario(id, usuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Conta bancária não encontrada"));
    }
}
