package com.senac.projeto3.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(length = 6, nullable = false)
    private LocalDateTime fim;

    @Column(length = 6, nullable = false)
    private LocalDateTime inicio;

    @Column(nullable = false)
    private String reservado_para;

    @ManyToOne
    @JoinColumn(name = "sala_id")
    private  Sala sala;

    private LocalTime tempo;

    public LocalDateTime getFim() {
        return fim;
    }

    public void setFim(LocalDateTime fim) {
        this.fim = fim;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public void setInicio(LocalDateTime inicio) {
        this.inicio = inicio;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReservado_para() {
        return reservado_para;
    }

    public void setReservado_para(String reservado_para) {
        this.reservado_para = reservado_para;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public LocalTime getTempo() {
        return tempo;
    }

    public void setTempo(LocalTime tempo) {
        this.tempo = tempo;
    }
}
