package com.granaclara.gestao.infrastructure.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

//Extrai e valida o JWT da requisição
@Component
public class JwtRequestFilter extends OncePerRequestFilter {
    private final JwtUtil jwtUtil;
    private final UserDetailsService userDetailsService;

    public JwtRequestFilter(JwtUtil jwtUtil, UserDetailsService userDetailsService) {
        this.jwtUtil = jwtUtil;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        //Obtem o valor do cabeçalho "Authorization" da requisição
        final String authorizaionHeader = request.getHeader("Authorization");

        //Verifica se o cabeçalho existe e começa com "Bearer "
        if (authorizaionHeader != null && authorizaionHeader.startsWith("Bearer ")) {
            //Extrai o token JWT do cabeçalho
            final String token = authorizaionHeader.substring("Bearer ".length());
            //Extrai o nome de usuario do token JWT
            final String username = jwtUtil.extractUsername(token);

            //Se o nome de usuario não for nulo e o usuario não estiver autenticado ainda
            if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                //Carrega os detalhes do usuario a partir do nome de usuario
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                //Valida o token JWT
                if (jwtUtil.validateToken(token, username)) {
                    //cria um objeto de autenticação com as ingormações do usuario
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities());
                    //Define a autenticidade no contexto de segurança
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        }

        //Continua a cadeia de filtros, permitindo que a requisição prossiga
        filterChain.doFilter(request, response);
    }
}
