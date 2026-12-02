package com.example.eventos.service;

import com.example.eventos.dto.ParticipanteRequest;
import com.example.eventos.dto.ParticipanteResponse;
import com.example.eventos.exception.ApiException;
import com.example.eventos.model.Evento;
import com.example.eventos.model.Participante;
import com.example.eventos.repository.ParticipanteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@Transactional
public class ParticipanteService {

    private final ParticipanteRepository repository;
    private final EventoService eventoService;

    public ParticipanteService(ParticipanteRepository repository, EventoService eventoService) {
        this.repository = repository;
        this.eventoService = eventoService;
    }

    @Transactional(readOnly = true)
    public List<ParticipanteResponse> listar(Long eventoId, String emailLogado) {
        eventoService.buscarDoOrganizador(eventoId, emailLogado);
        return repository.findByEventoIdOrderByNomeAsc(eventoId).stream()
                .map(ParticipanteResponse::de)
                .toList();
    }

    public ParticipanteResponse adicionar(Long eventoId, ParticipanteRequest dados, String emailLogado) {
        Evento evento = eventoService.buscarDoOrganizador(eventoId, emailLogado);
        String email = dados.email().trim().toLowerCase(Locale.ROOT);

        if (repository.existsByEventoIdAndEmail(eventoId, email)) {
            throw new ApiException(HttpStatus.CONFLICT, "Este e-mail já está inscrito no evento");
        }
        if (repository.countByEventoId(eventoId) >= evento.getCapacidade()) {
            throw new ApiException(HttpStatus.CONFLICT, "O evento está lotado");
        }
        return ParticipanteResponse.de(
                repository.save(new Participante(dados.nome().trim(), email, evento)));
    }

    public void remover(Long eventoId, Long participanteId, String emailLogado) {
        eventoService.buscarDoOrganizador(eventoId, emailLogado);
        Participante participante = repository.findByIdAndEventoId(participanteId, eventoId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Participante não encontrado"));
        repository.delete(participante);
    }
}
