package com.example.eventos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistroRequest(
        @Schema(example = "Maria Souza")
        @NotBlank(message = "Informe o nome")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
        String nome,

        @Schema(example = "maria@exemplo.com")
        @NotBlank(message = "Informe o e-mail")
        @Email(message = "E-mail inválido")
        String email,

        // O BCrypt considera no máximo 72 bytes
        @Schema(example = "senha123")
        @NotBlank(message = "Informe a senha")
        @Size(min = 6, max = 30, message = "A senha deve ter de 6 a 30 caracteres")
        String senha
) {
}
