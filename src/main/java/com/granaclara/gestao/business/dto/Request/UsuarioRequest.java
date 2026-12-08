package com.granaclara.gestao.business.dto.Request;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record UsuarioRequest(@NotEmpty(message = "Nome é obrigatório") String nome,
                             @NotEmpty(message = "Sobrenome é obrigatório") String sobrenome,
                             @NotNull(message = "Data de nascimento é obrigatória") @JsonFormat(pattern = "dd/MM/yyyy") LocalDate dtNascimento,
                             @NotEmpty(message = "CPF é obrigatório") String cpf,
                             @NotEmpty(message = "Email é obrigatório") String email) {
}
