package com.senac.projeto3.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;
import java.sql.Time;
import java.util.Date;

@Entity
public class DiasSemAlocacao {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long Id;

    @Column( length = 11, nullable = false)
    private Date diasSemAlocacaoDate;

    @Column(length = 11, nullable = false)
    private Integer diasSemAlocacaoDiaSemana;

    @Column(nullable = false)
    private Time diasSemAlocacaoHorarioInicio;

    @Column(nullable = false)
    private Time diasSemAlocacaoHorarioFim;

    @Column(length = 11, nullable = false)
    private Integer diasSemAlocacaoStatus;

    @ManyToOne
    @JoinColumn( name = "ambiente_id")
    private Ambiente ambiente;


    public Long getId() {
        return Id;
    }

    public void setId(Long Id) {
        this.Id = Id;
    }

    public Date getDiasSemAlocacaoDate() {
        return diasSemAlocacaoDate;
    }

    public void setDiasSemAlocacaoDate(Date diasSemAlocacaoDate) {
        this.diasSemAlocacaoDate = diasSemAlocacaoDate;
    }

    public Integer getDiasSemAlocacaoDiaSemana() {
        return diasSemAlocacaoDiaSemana;
    }

    public void setDiasSemAlocacaoDiaSemana(Integer diasSemAlocacaoDiaSemana) {
        this.diasSemAlocacaoDiaSemana = diasSemAlocacaoDiaSemana;
    }

    public Time getDiasSemAlocacaoHorarioInicio() {
        return diasSemAlocacaoHorarioInicio;
    }

    public void setDiasSemAlocacaoHorarioInicio(Time diasSemAlocacaoHorarioInicio) {
        this.diasSemAlocacaoHorarioInicio = diasSemAlocacaoHorarioInicio;
    }

    public Time getDiasSemAlocacaoHorarioFim() {
        return diasSemAlocacaoHorarioFim;
    }

    public void setDiasSemAlocacaoHorarioFim(Time diasSemAlocacaoHorarioFim) {
        this.diasSemAlocacaoHorarioFim = diasSemAlocacaoHorarioFim;
    }

    public Integer getDiasSemAlocacaoStatus() {
        return diasSemAlocacaoStatus;
    }

    public void setDiasSemAlocacaoStatus(Integer diasSemAlocacaoStatus) {
        this.diasSemAlocacaoStatus = diasSemAlocacaoStatus;
    }

    public Ambiente getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(Ambiente ambiente) {
        this.ambiente = ambiente;
    }
}
