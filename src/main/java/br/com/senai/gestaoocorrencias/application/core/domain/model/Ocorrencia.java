package br.com.senai.gestaoocorrencias.application.core.domain.model;

import br.com.senai.gestaoocorrencias.application.core.domain.enums.CategoriaOcorrencia;
import br.com.senai.gestaoocorrencias.application.core.domain.enums.TipoOcorrencia;

import java.time.LocalDate;
import java.time.LocalTime;

public class Ocorrencia {
    private Long id;
    private Turma turma;
    private Aluno aluno;
    private Usuario professor;
    private LocalDate data;
    private LocalTime hora;
    private CategoriaOcorrencia categoria;
    private TipoOcorrencia tipo;
    private String descricao;

    public Ocorrencia() {
    }

    public Ocorrencia(Long id, Turma turma, Aluno aluno, Usuario professor, LocalDate data,
                      LocalTime hora, CategoriaOcorrencia categoria, TipoOcorrencia tipo, String descricao) {
        this.id = id;
        this.turma = turma;
        this.aluno = aluno;
        this.professor = professor;
        this.data = data;
        this.hora = hora;
        this.categoria = categoria;
        this.tipo = tipo;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public Turma getTurma() {
        return turma;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Usuario getProfessor() {
        return professor;
    }

    public LocalDate getData() {
        return data;
    }

    public LocalTime getHora() {
        return hora;
    }

    public CategoriaOcorrencia getCategoria() {
        return categoria;
    }

    public TipoOcorrencia getTipo() {
        return tipo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public void setProfessor(Usuario professor) {
        this.professor = professor;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public void setCategoria(CategoriaOcorrencia categoria) {
        this.categoria = categoria;
    }

    public void setTipo(TipoOcorrencia tipo) {
        this.tipo = tipo;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}