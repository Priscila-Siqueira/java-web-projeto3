package com.senac.projeto3.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;

import java.sql.Time;
import java.util.Date;

@Entity
public class PlanejamentoAlocacao {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Date planejamentoAlocacaoData;

    private Time planejamentoAlocacaoHoraInicio;

    private Time planejamentoAlocacaoHoraFim;

    private String planejamentoAlocacaoObservacao;

    @Column(length = 11)
    private Integer planejamentoAlocacaoStatus;

    @ManyToOne
    @JoinColumn(name = "ambiente_id")
    private  Ambiente ambiente;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private  Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "reserva_id")
    private  Reserva reserva;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getPlanejamentoAlocacaoData() {
        return planejamentoAlocacaoData;
    }

    public void setPlanejamentoAlocacaoData(Date planejamentoAlocacaoData) {
        this.planejamentoAlocacaoData = planejamentoAlocacaoData;
    }

    public Time getPlanejamentoAlocacaoHoraInicio() {
        return planejamentoAlocacaoHoraInicio;
    }

    public void setPlanejamentoAlocacaoHoraInicio(Time planejamentoAlocacaoHoraInicio) {
        this.planejamentoAlocacaoHoraInicio = planejamentoAlocacaoHoraInicio;
    }

    public Time getPlanejamentoAlocacaoHoraFim() {
        return planejamentoAlocacaoHoraFim;
    }

    public void setPlanejamentoAlocacaoHoraFim(Time planejamentoAlocacaoHoraFim) {
        this.planejamentoAlocacaoHoraFim = planejamentoAlocacaoHoraFim;
    }

    public String getPlanejamentoAlocacaoObservacao() {
        return planejamentoAlocacaoObservacao;
    }

    public void setPlanejamentoAlocacaoObservacao(String planejamentoAlocacaoObservacao) {
        this.planejamentoAlocacaoObservacao = planejamentoAlocacaoObservacao;
    }

    public Integer getPlanejamentoAlocacaoStatus() {
        return planejamentoAlocacaoStatus;
    }

    public void setPlanejamentoAlocacaoStatus(Integer planejamentoAlocacaoStatus) {
        this.planejamentoAlocacaoStatus = planejamentoAlocacaoStatus;
    }

    public Ambiente getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(Ambiente ambiente) {
        this.ambiente = ambiente;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }
}
