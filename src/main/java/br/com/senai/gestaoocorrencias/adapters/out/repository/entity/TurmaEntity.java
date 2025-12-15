package br.com.senai.gestaoocorrencias.adapters.out.repository.entity;

import br.com.senai.gestaoocorrencias.application.core.domain.enums.Turno;
import br.com.senai.gestaoocorrencias.application.core.domain.model.Turma;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "turmas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TurmaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome_turma")
    private String nomeTurma;

    @Enumerated(EnumType.STRING)
    private Turno turno;

    private Integer ano;

    private Integer semestre;
}