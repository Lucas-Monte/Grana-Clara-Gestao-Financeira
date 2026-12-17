package com.granaclara.gestao.business.dto.Response;

import com.granaclara.gestao.infrastructure.model.Usuario;
import java.time.LocalDate;

public record UsuarioResponse(Long id,
                              String nome,
                              String sobrenome,
                              LocalDate dtNascimento,
                              String cpf,
                              String email) {

    public static UsuarioResponse from(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNome(),
                usuario.getSobrenome(),
                usuario.getDtNascimento(),
                usuario.getCpf(),
                usuario.getEmail());
    }
}
