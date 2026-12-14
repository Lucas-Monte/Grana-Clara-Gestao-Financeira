package com.granaclara.gestao.infrastructure.repository;

import com.granaclara.gestao.infrastructure.model.Lancamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LancamentoRepository extends JpaRepository<Lancamento, Long> {

}
