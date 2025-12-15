package br.com.senai.gestaoocorrencias.application.core.domain.model;

import java.time.LocalDate;

public class Aluno {
    private Long id;
    private String foto;
    private String nome;
    private LocalDate dataNascimento;

    public Aluno() {
    }

    public Aluno(Long id, String foto, String nome, LocalDate dataNascimento) {
        this.id = id;
        this.foto = foto;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
    }

    public Long getId() {
        return id;
    }

    public String getFoto() {
        return foto;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }
}