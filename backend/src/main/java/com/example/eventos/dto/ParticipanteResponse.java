package com.example.eventos.dto;

import com.example.eventos.model.Participante;

public record ParticipanteResponse(Long id, String nome, String email) {

    public static ParticipanteResponse de(Participante participante) {
        return new ParticipanteResponse(
                participante.getId(),
                participante.getNome(),
                participante.getEmail()
        );
    }
}
