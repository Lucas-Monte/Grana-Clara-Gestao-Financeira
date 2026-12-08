package com.granaclara.gestao.business.dto.Request;

import jakarta.validation.constraints.NotEmpty;

public record LoginRequest(@NotEmpty(message = "email é obrigatório") String email,
                           @NotEmpty(message = "senha é obrigatório")String senha) {
}
