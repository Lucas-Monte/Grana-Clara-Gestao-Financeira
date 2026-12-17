package com.granaclara.gestao.business.dto.Response;

import com.granaclara.gestao.infrastructure.model.CartaoCredito;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CartaoCreditoResponse(Long id,
                                    String nome,
                                    BigDecimal limite,
                                    BigDecimal limiteUtilizado,
                                    LocalDate vencimento,
                                    Long contaBancariaId) {

    public static CartaoCreditoResponse from(CartaoCredito cartao) {
        return new CartaoCreditoResponse(
                cartao.getId(),
                cartao.getNome(),
                cartao.getLimite(),
                cartao.getLimiteUtilizado(),
                cartao.getVencimentoFatura(),
                cartao.getContaBancaria().getId());
    }
}
