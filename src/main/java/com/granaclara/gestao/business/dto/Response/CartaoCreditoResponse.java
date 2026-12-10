package com.granaclara.gestao.business.dto.Response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CartaoCreditoResponse(Long id,
                                    String nome,
                                    BigDecimal limite,
                                    BigDecimal limiteUtilizado,
                                    LocalDate vencimento,
                                    Long contaBancariaId) {
}
