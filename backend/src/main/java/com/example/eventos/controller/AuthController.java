package com.example.eventos.controller;

import com.example.eventos.dto.AuthResponse;
import com.example.eventos.dto.ErroResponse;
import com.example.eventos.dto.LoginRequest;
import com.example.eventos.dto.RegistroRequest;
import com.example.eventos.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@Tag(name = "Autenticação", description = "Cadastro e login de usuários (rotas públicas)")
@SecurityRequirements // lista vazia: estas rotas não exigem token
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar usuário", description = "Cria a conta e já devolve o token JWT.")
    @ApiResponse(responseCode = "201", description = "Usuário criado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    @ApiResponse(responseCode = "409", description = "E-mail já cadastrado",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    public AuthResponse registrar(@Valid @RequestBody RegistroRequest dados) {
        return service.registrar(dados);
    }

    @PostMapping("/login")
    @Operation(summary = "Fazer login", description = "Valida e-mail e senha e devolve o token JWT.")
    @ApiResponse(responseCode = "200", description = "Login realizado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    @ApiResponse(responseCode = "401", description = "E-mail ou senha incorretos",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    public AuthResponse login(@Valid @RequestBody LoginRequest dados) {
        return service.login(dados);
    }
}
