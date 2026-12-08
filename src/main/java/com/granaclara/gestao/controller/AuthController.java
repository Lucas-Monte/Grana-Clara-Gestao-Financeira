package com.granaclara.gestao.controller;

import com.granaclara.gestao.business.dto.Request.LoginRequest;
import com.granaclara.gestao.business.dto.Request.RegisterUserRequest;
import com.granaclara.gestao.business.dto.Response.LoginResponse;
import com.granaclara.gestao.business.dto.Response.RegisterUserResponse;
import com.granaclara.gestao.infrastructure.exceptions.CpfJaExistenteException;
import com.granaclara.gestao.infrastructure.exceptions.EmailJaExistenteException;
import com.granaclara.gestao.infrastructure.model.Usuario;
import com.granaclara.gestao.infrastructure.repository.UsuarioRepository;
import com.granaclara.gestao.infrastructure.security.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UsuarioRepository usuarioRepository;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthController(UsuarioRepository usuarioRepository, AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.usuarioRepository = usuarioRepository;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        UsernamePasswordAuthenticationToken userAndPass = new UsernamePasswordAuthenticationToken(request.email(), request.senha());
        Authentication authentication = authenticationManager.authenticate(userAndPass);

        Usuario usuario = (Usuario) authentication.getPrincipal();
        String token = jwtUtil.generateToken(usuario.getEmail());
        return ResponseEntity.ok(new LoginResponse(token));
    }

    @PostMapping("/register")
    public ResponseEntity<RegisterUserResponse> register(@Valid @RequestBody RegisterUserRequest request) {
        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(request.nome());
        novoUsuario.setSobrenome(request.sobrenome());
        novoUsuario.setDtNascimento(request.dt_nascimento());
        if (usuarioRepository.existsByCpf(request.cpf())) {
            throw new CpfJaExistenteException();
        }
        novoUsuario.setCpf(request.cpf());


        if (usuarioRepository.existsByEmail(request.email())) {
            throw new EmailJaExistenteException();
        }
        novoUsuario.setEmail(request.email());

        novoUsuario.validaSenha(request.senha());
        novoUsuario.setSenha(passwordEncoder.encode(request.senha()));

        usuarioRepository.save(novoUsuario);

        return ResponseEntity.status(HttpStatus.CREATED).body(new RegisterUserResponse(novoUsuario.getNome(), novoUsuario.getSobrenome(), novoUsuario.getEmail(),novoUsuario.getCpf()));
    }
}
