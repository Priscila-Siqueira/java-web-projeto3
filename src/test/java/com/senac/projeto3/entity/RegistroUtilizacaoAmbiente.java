package com.senac.projeto3.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Entity
public class RegistroUtilizacaoAmbiente {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private LocalDateTime registroUtilizacaoAmbienteHoraEntrada;

    private LocalDateTime registroUtilizacaoAmbienteHoraSaida;

    @Column(length = 11)
    private Integer registroUtilizacaoAmbienteStatus;

    private String registroUtilizacaoAmbienteObservacao;

    @ManyToOne
    @JoinColumn(name = "planejamento_alocacao_id")
    private PlanejamentoAlocacao planejamentoAlocacao;

    @ManyToOne
    @JoinColumn(name = "ambiente_id")
    private Ambiente ambiente;

    @ManyToOne
    @JoinColumn(name = "usuario_id_retirada")
    @Column(nullable = false)
    private Usuario usuarioRetirada;

    @ManyToOne
    @JoinColumn(name = "usuario_id_devolucao")
    @Column(nullable = false)
    private Usuario usuarioDevolucao;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getRegistroUtilizacaoAmbienteHoraEntrada() {
        return registroUtilizacaoAmbienteHoraEntrada;
    }

    public void setRegistroUtilizacaoAmbienteHoraEntrada(LocalDateTime registroUtilizacaoAmbienteHoraEntrada) {
        this.registroUtilizacaoAmbienteHoraEntrada = registroUtilizacaoAmbienteHoraEntrada;
    }

    public LocalDateTime getRegistroUtilizacaoAmbienteHoraSaida() {
        return registroUtilizacaoAmbienteHoraSaida;
    }

    public void setRegistroUtilizacaoAmbienteHoraSaida(LocalDateTime registroUtilizacaoAmbienteHoraSaida) {
        this.registroUtilizacaoAmbienteHoraSaida = registroUtilizacaoAmbienteHoraSaida;
    }

    public Integer getRegistroUtilizacaoAmbienteStatus() {
        return registroUtilizacaoAmbienteStatus;
    }

    public void setRegistroUtilizacaoAmbienteStatus(Integer registroUtilizacaoAmbienteStatus) {
        this.registroUtilizacaoAmbienteStatus = registroUtilizacaoAmbienteStatus;
    }

    public String getRegistroUtilizacaoAmbienteObservacao() {
        return registroUtilizacaoAmbienteObservacao;
    }

    public void setRegistroUtilizacaoAmbienteObservacao(String registroUtilizacaoAmbienteObservacao) {
        this.registroUtilizacaoAmbienteObservacao = registroUtilizacaoAmbienteObservacao;
    }

    public PlanejamentoAlocacao getPlanejamentoAlocacao() {
        return planejamentoAlocacao;
    }

    public void setPlanejamentoAlocacao(PlanejamentoAlocacao planejamentoAlocacao) {
        this.planejamentoAlocacao = planejamentoAlocacao;
    }

    public Ambiente getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(Ambiente ambiente) {
        this.ambiente = ambiente;
    }

    public Usuario getUsuarioRetirada() {
        return usuarioRetirada;
    }

    public void setUsuarioRetirada(Usuario usuarioRetirada) {
        this.usuarioRetirada = usuarioRetirada;
    }

    public Usuario getUsuarioDevolucao() {
        return usuarioDevolucao;
    }

    public void setUsuarioDevolucao(Usuario usuarioDevolucao) {
        this.usuarioDevolucao = usuarioDevolucao;
    }
}
