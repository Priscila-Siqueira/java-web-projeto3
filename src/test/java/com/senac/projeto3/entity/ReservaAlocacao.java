package com.senac.projeto3.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;

import java.sql.Time;
import java.util.Date;

@Entity
public class ReservaAlocacao {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String reservaAlocacaoJustificativa;

    private Date reservaAlocacaoData;

    private Time reservaAlocacaoHoraInicio;

    private Time reservaAlocacaoHoraFim;

    @Column(length = 11)
    private Integer reservaAlocacaoStatus;

    @ManyToOne
    @JoinColumn( name = "usuario_id")
    private Usuario usuario;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getReservaAlocacaoJustificativa() {
        return reservaAlocacaoJustificativa;
    }

    public void setReservaAlocacaoJustificativa(String reservaAlocacaoJustificativa) {
        this.reservaAlocacaoJustificativa = reservaAlocacaoJustificativa;
    }

    public Date getReservaAlocacaoData() {
        return reservaAlocacaoData;
    }

    public void setReservaAlocacaoData(Date reservaAlocacaoData) {
        this.reservaAlocacaoData = reservaAlocacaoData;
    }

    public Time getReservaAlocacaoHoraInicio() {
        return reservaAlocacaoHoraInicio;
    }

    public void setReservaAlocacaoHoraInicio(Time reservaAlocacaoHoraInicio) {
        this.reservaAlocacaoHoraInicio = reservaAlocacaoHoraInicio;
    }

    public Time getReservaAlocacaoHoraFim() {
        return reservaAlocacaoHoraFim;
    }

    public void setReservaAlocacaoHoraFim(Time reservaAlocacaoHoraFim) {
        this.reservaAlocacaoHoraFim = reservaAlocacaoHoraFim;
    }

    public Integer getReservaAlocacaoStatus() {
        return reservaAlocacaoStatus;
    }

    public void setReservaAlocacaoStatus(Integer reservaAlocacaoStatus) {
        this.reservaAlocacaoStatus = reservaAlocacaoStatus;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
