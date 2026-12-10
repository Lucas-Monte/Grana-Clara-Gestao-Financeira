package com.granaclara.gestao.business.dto.Response;

import com.granaclara.gestao.infrastructure.model.enums.TipoContaBancaria;

import java.math.BigDecimal;

public record ContaBancariaResponse(Long id,
                                    String nome,
                                    BigDecimal saldo,
                                    TipoContaBancaria tipoContaBancaria,
                                    Long usuarioId) {
}
