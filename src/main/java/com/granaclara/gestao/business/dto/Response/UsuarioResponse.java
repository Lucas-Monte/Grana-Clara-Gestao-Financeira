package com.granaclara.gestao.business.dto.Response;

import java.time.LocalDate;

public record UsuarioResponse(Long id,
                              String nome,
                              String sobrenome,
                              LocalDate dtNascimento,
                              String cpf,
                              String email) {
}
