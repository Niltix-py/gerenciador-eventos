package com.example.eventos.dto;

import com.example.eventos.model.Evento;

import java.time.LocalDateTime;

public record EventoResponse(
        Long id,
        String titulo,
        String descricao,
        String local,
        LocalDateTime dataHora,
        Integer capacidade,
        long totalParticipantes,
        String organizadorNome,
        // Indica se o usuário logado pode editar e excluir o evento
        boolean souOrganizador
) {
    public static EventoResponse de(Evento evento, long totalParticipantes, String emailLogado) {
        return new EventoResponse(
                evento.getId(),
                evento.getTitulo(),
                evento.getDescricao(),
                evento.getLocal(),
                evento.getDataHora(),
                evento.getCapacidade(),
                totalParticipantes,
                evento.getOrganizador().getNome(),
                evento.getOrganizador().getEmail().equals(emailLogado)
        );
    }
}
