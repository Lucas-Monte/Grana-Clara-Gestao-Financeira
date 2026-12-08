package com.granaclara.gestao.business.dto.Request;

import jakarta.validation.constraints.NotEmpty;

public record FavorecidoRequest(@NotEmpty(message = "Nome é obrigatório") String nome) {
}
