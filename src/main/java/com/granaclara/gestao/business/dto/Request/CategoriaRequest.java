package com.granaclara.gestao.business.dto.Request;

import com.granaclara.gestao.infrastructure.model.enums.TipoCategoria;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record CategoriaRequest(@NotEmpty(message = "Nome da categoria é obrgatório") String nome,
                               @NotNull(message = "Tipo da categoria é obrigatório") TipoCategoria tipoCategoria) {
}
