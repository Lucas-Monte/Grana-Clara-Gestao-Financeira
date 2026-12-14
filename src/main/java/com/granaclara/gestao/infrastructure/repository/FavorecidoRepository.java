package com.granaclara.gestao.infrastructure.repository;

import com.granaclara.gestao.infrastructure.model.Favorecido;
import com.granaclara.gestao.infrastructure.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FavorecidoRepository extends JpaRepository<Favorecido, Long> {
    Optional<Favorecido> findByIdAndUsuario(Long id, Usuario usuario);
    List<Favorecido> findAllByUsuario(Usuario usuario);
}
