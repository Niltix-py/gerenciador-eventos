package com.example.eventos.service;

import com.example.eventos.dto.EventoRequest;
import com.example.eventos.dto.EventoResponse;
import com.example.eventos.exception.ApiException;
import com.example.eventos.model.Evento;
import com.example.eventos.repository.EventoRepository;
import com.example.eventos.repository.ParticipanteRepository;
import com.example.eventos.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EventoService {

    private final EventoRepository eventoRepository;
    private final ParticipanteRepository participanteRepository;
    private final UsuarioRepository usuarioRepository;

    public EventoService(EventoRepository eventoRepository,
                         ParticipanteRepository participanteRepository,
                         UsuarioRepository usuarioRepository) {
        this.eventoRepository = eventoRepository;
        this.participanteRepository = participanteRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public List<EventoResponse> listar(String emailLogado) {
        return eventoRepository.findAllByOrderByDataHoraAsc().stream()
                .map(evento -> responder(evento, emailLogado))
                .toList();
    }

    @Transactional(readOnly = true)
    public EventoResponse buscar(Long id, String emailLogado) {
        return responder(buscarEvento(id), emailLogado);
    }

    public EventoResponse criar(EventoRequest dados, String emailLogado) {
        Evento evento = new Evento();
        evento.setOrganizador(usuarioRepository.findByEmail(emailLogado).orElseThrow());
        preencher(evento, dados);
        return responder(eventoRepository.save(evento), emailLogado);
    }

    public EventoResponse atualizar(Long id, EventoRequest dados, String emailLogado) {
        Evento evento = buscarDoOrganizador(id, emailLogado);
        if (dados.capacidade() < participanteRepository.countByEventoId(id)) {
            throw new ApiException(HttpStatus.CONFLICT,
                    "A capacidade não pode ser menor que o número de participantes inscritos");
        }
        preencher(evento, dados);
        return responder(eventoRepository.save(evento), emailLogado);
    }

    public void excluir(Long id, String emailLogado) {
        eventoRepository.delete(buscarDoOrganizador(id, emailLogado));
    }

    /** Busca o evento e garante que o usuário logado é o organizador. */
    Evento buscarDoOrganizador(Long id, String emailLogado) {
        Evento evento = buscarEvento(id);
        if (!evento.getOrganizador().getEmail().equals(emailLogado)) {
            throw new ApiException(HttpStatus.FORBIDDEN,
                    "Apenas o organizador pode gerenciar este evento");
        }
        return evento;
    }

    private Evento buscarEvento(Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Evento não encontrado"));
    }

    private void preencher(Evento evento, EventoRequest dados) {
        evento.setTitulo(dados.titulo().trim());
        evento.setDescricao(dados.descricao());
        evento.setLocal(dados.local().trim());
        evento.setDataHora(dados.dataHora());
        evento.setCapacidade(dados.capacidade());
    }

    private EventoResponse responder(Evento evento, String emailLogado) {
        long total = participanteRepository.countByEventoId(evento.getId());
        return EventoResponse.de(evento, total, emailLogado);
    }
}
