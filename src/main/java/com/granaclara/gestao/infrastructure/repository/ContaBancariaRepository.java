package com.granaclara.gestao.infrastructure.repository;

import com.granaclara.gestao.infrastructure.model.ContaBancaria;
import com.granaclara.gestao.infrastructure.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ContaBancariaRepository extends JpaRepository<ContaBancaria, Long> {
    Optional<ContaBancaria> findByIdAndUsuario(Long id, Usuario usuario);
    List<ContaBancaria> findAllByUsuario(Usuario usuario);
}
