package com.example.eventos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ParticipanteRequest(
        @Schema(example = "Carlos Lima")
        @NotBlank(message = "Informe o nome")
        @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
        String nome,

        @Schema(example = "carlos@exemplo.com")
        @NotBlank(message = "Informe o e-mail")
        @Email(message = "E-mail inválido")
        String email
) {
}
