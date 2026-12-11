package com.granaclara.gestao.business.dto.Response;

import com.granaclara.gestao.infrastructure.model.ContaBancaria;
import com.granaclara.gestao.infrastructure.model.enums.FormaPagamento;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LancamentoResponse(Long id,
                                 LocalDate dataLancamento,
                                 BigDecimal valor,
                                 FormaPagamento formaPagamento,
                                 Integer parcelas,
                                 BigDecimal juros,
                                 Long contaBancariaId,
                                 Long cartaoCreditoId,
                                 Long favorecidoId,
                                 Long categoriaId,
                                 Long usuarioId) {
}
