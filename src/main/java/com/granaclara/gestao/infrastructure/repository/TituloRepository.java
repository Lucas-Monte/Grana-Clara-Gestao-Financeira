package com.granaclara.gestao.infrastructure.repository;

import com.granaclara.gestao.infrastructure.model.Titulo;
import com.granaclara.gestao.infrastructure.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TituloRepository extends JpaRepository<Titulo, Long> {
    Optional<Titulo> findByIdAndUsuario(Long id, Usuario usuario);
    List<Titulo> findAllByUsuario(Usuario usuario);
}
