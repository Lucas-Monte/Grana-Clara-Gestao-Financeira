package com.granaclara.gestao.business.dto.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CartaoCreditoRequest(@NotEmpty(message = "Nome é obrigatório") String nome,
                                   @NotNull(message = "Limite é obrigatório")BigDecimal limite,
                                   @NotNull(message = "Limite utilizado é obrigatório") BigDecimal limiteUtilizado,
                                   @NotNull(message = "Vencimento é obrigatório") @JsonFormat(pattern = "dd") LocalDate vencimento,
                                   @NotNull(message = "Conta Bancaria é obrigatória") Long contaBancariaId) {
}
