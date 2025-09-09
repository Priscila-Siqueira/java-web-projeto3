package com.senac.projeto3.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import org.springframework.data.annotation.Id;

@Entity
public class Ambiente {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(length = 45)
    private String ambienteDescricao;

    @Column(length = 11, nullable = false)
    private Integer ambienteAndar;

    @Column(length = 45)
    private String ambienteTipo;

    @Column(length = 11)
    private Integer ambienteNumeroPcs;

    @Column(length = 11)
    private Integer ambienteCapacidade;

    @Column(length = 11)
    private Integer ambienteStatus;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAmbienteDescricao() {
        return ambienteDescricao;
    }

    public void setAmbienteDescricao(String ambienteDescricao) {
        this.ambienteDescricao = ambienteDescricao;
    }

    public Integer getAmbienteAndar() {
        return ambienteAndar;
    }

    public void setAmbienteAndar(Integer ambienteAndar) {
        this.ambienteAndar = ambienteAndar;
    }

    public String getAmbienteTipo() {
        return ambienteTipo;
    }

    public void setAmbienteTipo(String ambienteTipo) {
        this.ambienteTipo = ambienteTipo;
    }

    public Integer getAmbienteNumeroPcs() {
        return ambienteNumeroPcs;
    }

    public void setAmbienteNumeroPcs(Integer ambienteNumeroPcs) {
        this.ambienteNumeroPcs = ambienteNumeroPcs;
    }

    public Integer getAmbienteCapacidade() {
        return ambienteCapacidade;
    }

    public void setAmbienteCapacidade(Integer ambienteCapacidade) {
        this.ambienteCapacidade = ambienteCapacidade;
    }

    public Integer getAmbienteStatus() {
        return ambienteStatus;
    }

    public void setAmbienteStatus(Integer ambienteStatus) {
        this.ambienteStatus = ambienteStatus;
    }
}
