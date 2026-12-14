package com.granaclara.gestao.business.dto.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record TituloRequest(@NotNull(message = "Competencia é obrigatória") @JsonFormat(pattern = "MM/yyyy") LocalDate competencia,
                            @JsonFormat(pattern = "dd/MM/yyyy") LocalDate data_pagamento,
                            @NotNull(message = "Data de provisao é obrigatória") @JsonFormat(pattern = "dd/MM/yyyy") LocalDate data_provisao_pagamento,
                            @NotNull(message = "Lançamento id é obrigatório") Long lancamentoId,
                            @NotNull(message = "Usuario id é obrigatório") Long usuarioId) {
}
