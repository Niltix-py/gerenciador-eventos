package com.example.eventos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @Schema(example = "maria@exemplo.com")
        @NotBlank(message = "Informe o e-mail")
        String email,

        @Schema(example = "senha123")
        @NotBlank(message = "Informe a senha")
        String senha
) {
}
