package com.granaclara.gestao.business.dto.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record RegisterUserRequest(@NotEmpty(message = "Nome é obrigatório") String nome,
                                  @NotEmpty(message = "Sobrenome é obrigatório") String sobrenome,
                                  @NotNull(message = "Data de nascimento é obrigatória") @JsonFormat(pattern = "dd/MM/yyyy") LocalDate dt_nascimento,
                                  @NotEmpty(message = "CPF é obrigatório") String cpf,
                                  @NotEmpty(message = "E-mail é obrigatório") String email,
                                  @NotEmpty(message = "Senha é obrigatória") String senha) {
}
