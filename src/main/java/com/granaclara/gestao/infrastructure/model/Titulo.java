package com.granaclara.gestao.infrastructure.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.granaclara.gestao.infrastructure.exceptions.TituloException;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "titulo")
public class Titulo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "titulo_id")
    private Long id;
    @Column(nullable = false)
    @JsonFormat(pattern = "MM/yyyy")
    private LocalDate competencia;
    @Column(name = "dt_pagamento")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate data_pagamento;
    @Column(name = "dt_provisao_pagamento")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate data_provisao_pagamento;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lancamento_id", nullable = false)
    private Lancamento lancamento;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;


    public void alterarDataPagamento(LocalDate novaData) {
        if (novaData == null) throw new TituloException("Não é possível definir uma data de pagamento nula");
        if (novaData.isBefore(lancamento.getDataLancamento())) throw new TituloException("Não é possível fazer um pagamento antes da data de lançamento");
        this.data_pagamento = novaData;
    }

}
