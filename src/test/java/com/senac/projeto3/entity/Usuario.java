package com.senac.projeto3.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Entity
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String usuarioNome;

    @Column(length = 45, nullable = false)
    private String usuarioMatricula;

    @Column(length = 11)
    private  Integer usuarioTipo;

    @Column(length = 11)
    private Integer usuarioStatus;

    @Column(nullable = false)
    private LocalDateTime usuarioLogDataCriacao;

    @Column(length = 11, nullable = false)
    private Integer usuarioLodResponsavelId;


    public String getUsuarioNome() {
        return usuarioNome;
    }

    public void setUsuarioNome(String usuarioNome) {
        this.usuarioNome = usuarioNome;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsuarioMatricula() {
        return usuarioMatricula;
    }

    public void setUsuarioMatricula(String usuarioMatricula) {
        this.usuarioMatricula = usuarioMatricula;
    }

    public Integer getUsuarioTipo() {
        return usuarioTipo;
    }

    public void setUsuarioTipo(Integer usuarioTipo) {
        this.usuarioTipo = usuarioTipo;
    }

    public Integer getUsuarioStatus() {
        return usuarioStatus;
    }

    public void setUsuarioStatus(Integer usuarioStatus) {
        this.usuarioStatus = usuarioStatus;
    }

    public LocalDateTime getUsuarioLogDataCriacao() {
        return usuarioLogDataCriacao;
    }

    public void setUsuarioLogDataCriacao(LocalDateTime usuarioLogDataCriacao) {
        this.usuarioLogDataCriacao = usuarioLogDataCriacao;
    }

    public Integer getUsuarioLodResponsavelId() {
        return usuarioLodResponsavelId;
    }

    public void setUsuarioLodResponsavelId(Integer usuarioLodResponsavelId) {
        this.usuarioLodResponsavelId = usuarioLodResponsavelId;
    }
}
