package com.granaclara.gestao.business.dto.Response;

import com.granaclara.gestao.infrastructure.model.ContaBancaria;
import com.granaclara.gestao.infrastructure.model.enums.TipoContaBancaria;

import java.math.BigDecimal;

public record ContaBancariaResponse(Long id,
                                    String nome,
                                    BigDecimal saldo,
                                    TipoContaBancaria tipoContaBancaria,
                                    Long usuarioId) {

    public static ContaBancariaResponse from(ContaBancaria conta) {
        return new ContaBancariaResponse(
                conta.getId(),
                conta.getNome(),
                conta.getSaldo(),
                conta.getTipoContaBancaria(),
                conta.getUsuario().getId());
    }
}
