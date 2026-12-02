package com.example.eventos.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record EventoRequest(
        @Schema(example = "Semana da Computação")
        @NotBlank(message = "Informe o título")
        @Size(max = 100, message = "O título deve ter no máximo 100 caracteres")
        String titulo,

        @Schema(example = "Palestras e oficinas de tecnologia")
        @Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres")
        String descricao,

        @Schema(example = "Auditório principal")
        @NotBlank(message = "Informe o local")
        @Size(max = 150, message = "O local deve ter no máximo 150 caracteres")
        String local,

        @Schema(example = "2027-03-15T19:00:00")
        @NotNull(message = "Informe a data e a hora")
        LocalDateTime dataHora,

        @Schema(example = "50")
        @NotNull(message = "Informe a capacidade")
        @Min(value = 1, message = "A capacidade deve ser de pelo menos 1 pessoa")
        @Max(value = 100000, message = "A capacidade deve ser de no máximo 100000 pessoas")
        Integer capacidade
) {
}
