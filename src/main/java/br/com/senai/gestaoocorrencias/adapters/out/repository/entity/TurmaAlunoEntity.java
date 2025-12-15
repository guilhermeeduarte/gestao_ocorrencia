package br.com.senai.gestaoocorrencias.adapters.out.repository.entity;

import br.com.senai.gestaoocorrencias.application.core.domain.model.TurmaAluno;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "turmas_alunos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TurmaAlunoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "turma_id")
    private TurmaEntity turma;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aluno_id")
    private AlunoEntity aluno;
}