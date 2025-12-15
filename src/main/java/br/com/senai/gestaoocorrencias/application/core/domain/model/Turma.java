package br.com.senai.gestaoocorrencias.application.core.domain.model;

import br.com.senai.gestaoocorrencias.application.core.domain.enums.Turno;

public class Turma {
    private Long id;
    private String nomeTurma;
    private Turno turno;
    private Integer ano;
    private Integer semestre;

    public Turma() {
    }

    public Turma(Long id, String nomeTurma, Turno turno, Integer ano, Integer semestre) {
        this.id = id;
        this.nomeTurma = nomeTurma;
        this.turno = turno;
        this.ano = ano;
        this.semestre = semestre;
    }

    public Long getId() {
        return id;
    }

    public String getNomeTurma() {
        return nomeTurma;
    }

    public Turno getTurno() {
        return turno;
    }

    public Integer getAno() {
        return ano;
    }

    public Integer getSemestre() {
        return semestre;
    }

    public void setNomeTurma(String nomeTurma) {
        this.nomeTurma = nomeTurma;
    }

    public void setTurno(Turno turno) {
        this.turno = turno;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public void setSemestre(Integer semestre) {
        this.semestre = semestre;
    }
}