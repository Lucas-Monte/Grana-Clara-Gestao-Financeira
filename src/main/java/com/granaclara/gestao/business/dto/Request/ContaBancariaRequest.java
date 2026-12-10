package com.granaclara.gestao.business.dto.Request;

import com.granaclara.gestao.infrastructure.model.enums.TipoContaBancaria;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ContaBancariaRequest(@NotEmpty(message = "Nome é obrigatório") String nome,
                                   @NotNull(message = "Saldo é obrigaório")BigDecimal saldo,
                                   @NotEmpty(message = "Tipo da conta é obrigatório")TipoContaBancaria tipoContaBancaria) {
}
