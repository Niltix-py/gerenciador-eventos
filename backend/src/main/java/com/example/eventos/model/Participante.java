package com.example.eventos.model;

import jakarta.persistence.*;

@Entity
@Table(
        name = "participantes",
        uniqueConstraints = @UniqueConstraint(columnNames = {"evento_id", "email"})
)
public class Participante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String email;

    // Muitos participantes pertencem a um evento
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "evento_id")
    private Evento evento;

    public Participante() {
    }

    public Participante(String nome, String email, Evento evento) {
        this.nome = nome;
        this.email = email;
        this.evento = evento;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public Evento getEvento() {
        return evento;
    }
}
