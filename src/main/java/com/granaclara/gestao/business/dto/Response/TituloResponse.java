package com.granaclara.gestao.business.dto.Response;

import java.time.LocalDate;

public record TituloResponse(Long id,
                             LocalDate competencia,
                             LocalDate data_pagamento,
                             LocalDate data_provisao_pagamento,
                             Long lancamentoId,
                             Long usuarioId) {
}
