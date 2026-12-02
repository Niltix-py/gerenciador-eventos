package com.example.eventos.controller;

import com.example.eventos.dto.ErroResponse;
import com.example.eventos.dto.ParticipanteRequest;
import com.example.eventos.dto.ParticipanteResponse;
import com.example.eventos.service.ParticipanteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventos/{eventoId}/participantes")
@Tag(name = "Participantes", description = "Inscritos de um evento (apenas o organizador)")
@ApiResponse(responseCode = "401", description = "Token ausente ou inválido",
        content = @Content(schema = @Schema(implementation = ErroResponse.class)))
@ApiResponse(responseCode = "403", description = "Usuário não é o organizador",
        content = @Content(schema = @Schema(implementation = ErroResponse.class)))
@ApiResponse(responseCode = "404", description = "Evento ou participante não encontrado",
        content = @Content(schema = @Schema(implementation = ErroResponse.class)))
public class ParticipanteController {

    private final ParticipanteService service;

    public ParticipanteController(ParticipanteService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar participantes", description = "Retorna os inscritos em ordem alfabética.")
    @ApiResponse(responseCode = "200", description = "Lista de participantes")
    public List<ParticipanteResponse> listar(
            @Parameter(description = "Identificador do evento") @PathVariable Long eventoId,
            Authentication auth) {
        return service.listar(eventoId, auth.getName());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Adicionar participante", description = "Inscreve uma pessoa, se houver vaga.")
    @ApiResponse(responseCode = "201", description = "Participante inscrito")
    @ApiResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    @ApiResponse(responseCode = "409", description = "E-mail já inscrito ou evento lotado",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    public ParticipanteResponse adicionar(
            @Parameter(description = "Identificador do evento") @PathVariable Long eventoId,
            @Valid @RequestBody ParticipanteRequest dados,
            Authentication auth) {
        return service.adicionar(eventoId, dados, auth.getName());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Remover participante", description = "Cancela a inscrição de uma pessoa.")
    @ApiResponse(responseCode = "204", description = "Participante removido")
    public void remover(
            @Parameter(description = "Identificador do evento") @PathVariable Long eventoId,
            @Parameter(description = "Identificador do participante") @PathVariable Long id,
            Authentication auth) {
        service.remover(eventoId, id, auth.getName());
    }
}
