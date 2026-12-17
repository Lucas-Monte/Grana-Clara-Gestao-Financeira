package com.granaclara.gestao.business.dto.Response;

import com.granaclara.gestao.infrastructure.model.Titulo;
import java.time.LocalDate;

public record TituloResponse(Long id,
                             LocalDate competencia,
                             LocalDate data_pagamento,
                             LocalDate data_provisao_pagamento,
                             Long lancamentoId,
                             Long usuarioId) {

    public static TituloResponse from(Titulo titulo) {
        return new TituloResponse(
                titulo.getId(),
                titulo.getCompetencia(),
                titulo.getData_pagamento(),
                titulo.getData_provisao_pagamento(),
                titulo.getLancamento().getId(),
                titulo.getUsuario().getId());
    }
}
