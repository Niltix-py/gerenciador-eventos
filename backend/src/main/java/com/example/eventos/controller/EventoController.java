package com.example.eventos.controller;

import com.example.eventos.dto.ErroResponse;
import com.example.eventos.dto.EventoRequest;
import com.example.eventos.dto.EventoResponse;
import com.example.eventos.service.EventoService;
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
@RequestMapping("/eventos")
@Tag(name = "Eventos", description = "CRUD de eventos (exige token JWT)")
@ApiResponse(responseCode = "401", description = "Token ausente ou inválido",
        content = @Content(schema = @Schema(implementation = ErroResponse.class)))
public class EventoController {

    private final EventoService service;

    public EventoController(EventoService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar eventos", description = "Retorna todos os eventos, ordenados por data.")
    @ApiResponse(responseCode = "200", description = "Lista de eventos")
    public List<EventoResponse> listar(Authentication auth) {
        return service.listar(auth.getName());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consultar evento por ID", description = "Retorna os dados de um evento.")
    @ApiResponse(responseCode = "200", description = "Evento encontrado")
    @ApiResponse(responseCode = "404", description = "Evento não encontrado",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    public EventoResponse buscar(
            @Parameter(description = "Identificador do evento") @PathVariable Long id,
            Authentication auth) {
        return service.buscar(id, auth.getName());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Criar evento", description = "O usuário logado passa a ser o organizador.")
    @ApiResponse(responseCode = "201", description = "Evento criado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    public EventoResponse criar(@Valid @RequestBody EventoRequest dados, Authentication auth) {
        return service.criar(dados, auth.getName());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar evento", description = "Permitido apenas ao organizador.")
    @ApiResponse(responseCode = "200", description = "Evento atualizado")
    @ApiResponse(responseCode = "400", description = "Dados inválidos",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    @ApiResponse(responseCode = "403", description = "Usuário não é o organizador",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    @ApiResponse(responseCode = "404", description = "Evento não encontrado",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    @ApiResponse(responseCode = "409", description = "Capacidade menor que o número de inscritos",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    public EventoResponse atualizar(
            @Parameter(description = "Identificador do evento") @PathVariable Long id,
            @Valid @RequestBody EventoRequest dados,
            Authentication auth) {
        return service.atualizar(id, dados, auth.getName());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Excluir evento",
            description = "Remove o evento e seus participantes. Permitido apenas ao organizador.")
    @ApiResponse(responseCode = "204", description = "Evento excluído")
    @ApiResponse(responseCode = "403", description = "Usuário não é o organizador",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    @ApiResponse(responseCode = "404", description = "Evento não encontrado",
            content = @Content(schema = @Schema(implementation = ErroResponse.class)))
    public void excluir(
            @Parameter(description = "Identificador do evento") @PathVariable Long id,
            Authentication auth) {
        service.excluir(id, auth.getName());
    }
}
