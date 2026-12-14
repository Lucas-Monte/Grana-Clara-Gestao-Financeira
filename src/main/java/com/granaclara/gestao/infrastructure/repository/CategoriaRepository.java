package com.granaclara.gestao.infrastructure.repository;

import com.granaclara.gestao.infrastructure.model.Categoria;
import com.granaclara.gestao.infrastructure.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    Optional<Categoria> findByIdAndUsuario(Long id, Usuario usuario);
    List<Categoria> findAllByUsuario(Usuario usuario);
}
