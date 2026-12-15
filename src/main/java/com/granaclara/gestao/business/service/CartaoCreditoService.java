package com.granaclara.gestao.business.service;

import com.granaclara.gestao.business.dto.Request.CartaoCreditoRequest;
import com.granaclara.gestao.business.dto.Response.CartaoCreditoResponse;
import com.granaclara.gestao.infrastructure.model.CartaoCredito;
import com.granaclara.gestao.infrastructure.model.Usuario;
import com.granaclara.gestao.infrastructure.repository.CartaoCreditoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CartaoCreditoService {

    private final CartaoCreditoRepository cartaoCreditoRepository;

    public CartaoCreditoService(CartaoCreditoRepository cartaoCreditoRepository) {
        this.cartaoCreditoRepository = cartaoCreditoRepository;
    }

    public CartaoCreditoResponse criar(CartaoCreditoRequest request, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public List<CartaoCreditoResponse> listar(Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public CartaoCreditoResponse buscarPorId(Long id, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public CartaoCreditoResponse alterar(Long id, CartaoCreditoRequest request, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    public void remover(Long id, Usuario usuario) {
        throw new UnsupportedOperationException("Não implementado");
    }

    private CartaoCredito buscarEntidade(Long id, Usuario usuario) {
        return cartaoCreditoRepository.findByIdAndContaBancariaUsuario(id, usuario)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cartão de crédito não encontrado"));
    }
}
