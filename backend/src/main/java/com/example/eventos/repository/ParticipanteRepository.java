package com.example.eventos.repository;

import com.example.eventos.model.Participante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ParticipanteRepository extends JpaRepository<Participante, Long> {

    List<Participante> findByEventoIdOrderByNomeAsc(Long eventoId);

    Optional<Participante> findByIdAndEventoId(Long id, Long eventoId);

    boolean existsByEventoIdAndEmail(Long eventoId, String email);

    long countByEventoId(Long eventoId);
}
