package com.granaclara.gestao.infrastructure.repository;

import com.granaclara.gestao.infrastructure.model.Titulo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TituloRepository extends JpaRepository<Titulo, Long> {

}
