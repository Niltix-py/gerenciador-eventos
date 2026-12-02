package com.example.eventos.service;

import com.example.eventos.auth.JwtService;
import com.example.eventos.dto.AuthResponse;
import com.example.eventos.dto.LoginRequest;
import com.example.eventos.dto.RegistroRequest;
import com.example.eventos.exception.ApiException;
import com.example.eventos.model.Usuario;
import com.example.eventos.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class AuthService {

    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(UsuarioRepository repository, PasswordEncoder passwordEncoder,
                       AuthenticationManager authenticationManager, JwtService jwtService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public AuthResponse registrar(RegistroRequest dados) {
        String email = normalizar(dados.email());
        if (repository.existsByEmail(email)) {
            throw new ApiException(HttpStatus.CONFLICT, "Este e-mail já está cadastrado");
        }
        Usuario usuario = repository.save(
                new Usuario(dados.nome().trim(), email, passwordEncoder.encode(dados.senha())));
        return responder(usuario);
    }

    public AuthResponse login(LoginRequest dados) {
        String email = normalizar(dados.email());
        // Lança AuthenticationException (401) se o e-mail ou a senha estiverem errados
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(email, dados.senha()));
        return responder(repository.findByEmail(email).orElseThrow());
    }

    private AuthResponse responder(Usuario usuario) {
        return new AuthResponse(jwtService.gerarToken(usuario), usuario.getNome(), usuario.getEmail());
    }

    private String normalizar(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
