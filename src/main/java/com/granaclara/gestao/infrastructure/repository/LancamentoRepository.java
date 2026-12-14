package com.granaclara.gestao.infrastructure.repository;

import com.granaclara.gestao.infrastructure.model.Lancamento;
import com.granaclara.gestao.infrastructure.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {
    Optional<Lancamento> findByIdAndUsuario(Long id, Usuario usuario);
    List<Lancamento> findAllByUsuario(Usuario usuario);
}
