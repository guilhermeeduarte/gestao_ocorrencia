package br.com.senai.gestaoocorrencias.application.core.domain.model;

public class TurmaAluno {
    private Long id;
    private Turma turma;
    private Aluno aluno;

    public TurmaAluno() {
    }

    public TurmaAluno(Long id, Turma turma, Aluno aluno) {
        this.id = id;
        this.turma = turma;
        this.aluno = aluno;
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

    public void setTurma(Turma turma) {
        this.turma = turma;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }
}