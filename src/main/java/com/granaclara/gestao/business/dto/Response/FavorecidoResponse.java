package com.granaclara.gestao.business.dto.Response;

import com.granaclara.gestao.infrastructure.model.Favorecido;
public record FavorecidoResponse(Long id,
                                 String nome,
                                 Long usuarioId) {

    public static FavorecidoResponse from(Favorecido favorecido) {
        return new FavorecidoResponse(
                favorecido.getId(),
                favorecido.getNome(),
                favorecido.getUsuario().getId());
    }
}
