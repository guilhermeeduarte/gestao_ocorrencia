package br.com.senai.gestaoocorrencias.adapters.out.repository.entity;

import br.com.senai.gestaoocorrencias.application.core.domain.enums.CategoriaOcorrencia;
import br.com.senai.gestaoocorrencias.application.core.domain.enums.TipoOcorrencia;
import br.com.senai.gestaoocorrencias.application.core.domain.model.Ocorrencia;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "ocorrencias")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OcorrenciaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "turma_id")
    private TurmaEntity turma;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "aluno_id")
    private AlunoEntity aluno;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "professor_id")
    private UsuarioEntity professor;

    private LocalDate data;

    private LocalTime hora;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    @Enumerated(EnumType.STRING)
    private CategoriaOcorrencia categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_id")
    @Enumerated(EnumType.STRING)
    private TipoOcorrencia tipo;

    private String descricao;
}