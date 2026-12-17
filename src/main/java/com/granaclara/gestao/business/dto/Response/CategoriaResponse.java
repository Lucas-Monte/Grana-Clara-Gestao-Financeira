package com.granaclara.gestao.business.dto.Response;

import com.granaclara.gestao.infrastructure.model.Categoria;
import com.granaclara.gestao.infrastructure.model.enums.TipoCategoria;

public record CategoriaResponse(Long id,
                                String nome,
                                TipoCategoria tipoCategoria,
                                Boolean ativo,
                                Long usuarioId) {

    public static CategoriaResponse from(Categoria categoria) {
        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNome(),
                categoria.getTipoCategoria(),
                categoria.getAtivo(),
                categoria.getUsuario().getId());
    }
}
