package br.com.senai.gestaoocorrencias.adapters.out.repository.entity;

import br.com.senai.gestaoocorrencias.application.core.domain.model.Aluno;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "alunos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AlunoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String foto;

    private String nome;

    @Column(name = "data_nascimento")
    private LocalDate dataNascimento;
}