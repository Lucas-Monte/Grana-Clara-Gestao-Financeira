package com.granaclara.gestao.infrastructure.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.granaclara.gestao.infrastructure.exceptions.SenhaInvalidaException;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;

@Getter
@Setter
@Entity(name = "usuario")
public class Usuario implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "usuario_id")
    private Long id;
    @Column(length = 100, nullable = false)
    private String nome;
    @Column(length = 100, nullable = false)
    private String sobrenome;
    @Column(name = "dt_nascimento", nullable = false)
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dtNascimento;
    @Column(length = 11, unique = true, nullable = false)
    private String cpf;
    @Column(length = 255, unique = true, nullable = false)
    private String email;
    @Column(length = 255, nullable = false)
    private String senha;

    private static final Pattern ESPECIAIS = Pattern.compile("[!@#$%&*?]");
    private static final Pattern NUMEROS = Pattern.compile("[0123456789]");
    boolean temEspecial = ESPECIAIS.matcher(senha).find();
    boolean temNumero = NUMEROS.matcher(senha).find();

    public Usuario() {
    }

    public void validaSenha(String senha) {
        if (this.senha.length() < 8 || !temEspecial || !temNumero || this.senha == null) {
            throw new SenhaInvalidaException();
        }
    }

    public void alterarDados(Usuario alterado) {
        this.nome = alterado.getNome();
        this.sobrenome = alterado.getSobrenome();
        this.dtNascimento = alterado.getDtNascimento();
        this.cpf = alterado.getCpf();
        this.email = alterado.getEmail();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public @Nullable String getPassword() {
        return senha;
    }

    @Override
    public String getUsername() {
        return email;
    }
}
