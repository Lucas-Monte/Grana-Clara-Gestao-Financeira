package com.granaclara.gestao.business.dto.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.granaclara.gestao.infrastructure.model.enums.FormaPagamento;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record LancamentoRequest(@NotNull(message = "Data do lançamento é obrigatória") @JsonFormat(pattern = "dd/MM/yyyy") LocalDate dataLancamento,
                                @NotNull(message = "Valor do lançamento é obrigatório")BigDecimal valor,
                                @NotNull(message = "Forma de Pagamento é obrigatória") FormaPagamento formaPagamento,
                                @NotNull(message = "Quantidade de parcelas é obrigatória") Integer parcelas,
                                @NotNull(message = "O juros é obrigatório") BigDecimal juros,
                                @NotNull(message = "O id da conta bancaria é obrigatório") Long contaBancariaId,
                                Long cartaoCreditoId,
                                @NotNull(message = "O id do favorecido é obrigatório") Long favorecidoId,
                                @NotNull(message = "O id da categoria é obrigatório") Long categoriaId) {
}
