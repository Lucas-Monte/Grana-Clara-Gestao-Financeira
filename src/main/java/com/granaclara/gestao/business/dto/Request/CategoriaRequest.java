package com.granaclara.gestao.business.dto.Request;

import com.granaclara.gestao.infrastructure.model.enums.TipoCategoria;
import jakarta.validation.constraints.NotEmpty;

public record CategoriaRequest(@NotEmpty(message = "Nome da categoria é obrgatório") String nome,
                               @NotEmpty(message = "Tipo da categoria é obrigatório")TipoCategoria tipoCategoria) {
}
