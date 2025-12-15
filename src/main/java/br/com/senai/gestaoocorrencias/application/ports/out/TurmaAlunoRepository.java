package br.com.senai.gestaoocorrencias.application.ports.out;

import br.com.senai.gestaoocorrencias.application.core.domain.model.TurmaAluno;

import java.util.List;

public interface TurmaAlunoRepository {
    TurmaAluno save(TurmaAluno turmaAluno);

    List<TurmaAluno> findByTurmaId(Long turmaId);
}