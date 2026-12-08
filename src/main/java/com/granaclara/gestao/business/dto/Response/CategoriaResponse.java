package com.granaclara.gestao.business.dto.Response;

import com.granaclara.gestao.infrastructure.model.enums.TipoCategoria;

public record CategoriaResponse(Long id,
                                String nome,
                                TipoCategoria tipoCategoria,
                                Long usuarioId) {
}
