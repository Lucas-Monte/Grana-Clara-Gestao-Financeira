package com.granaclara.gestao.infrastructure.repository;

import com.granaclara.gestao.infrastructure.model.CartaoCredito;
import com.granaclara.gestao.infrastructure.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartaoCreditoRepository extends JpaRepository<CartaoCredito, Long> {
    Optional<CartaoCredito> findByIdAndContaBancariaUsuario(Long id, Usuario usuario);
    List<CartaoCredito> findAllByContaBancariaUsuario(Usuario usuario);
}
