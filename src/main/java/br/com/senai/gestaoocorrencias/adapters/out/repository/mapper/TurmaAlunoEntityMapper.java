package br.com.senai.gestaoocorrencias.adapters.out.repository.mapper;

import br.com.senai.gestaoocorrencias.adapters.out.repository.entity.TurmaAlunoEntity;
import br.com.senai.gestaoocorrencias.application.core.domain.model.TurmaAluno;
import org.springframework.stereotype.Component;

@Component
public class TurmaAlunoEntityMapper {

    private final TurmaEntityMapper turmaEntityMapper;
    private final AlunoEntityMapper alunoEntityMapper;

    public TurmaAlunoEntityMapper (TurmaEntityMapper turmaEntityMapper, AlunoEntityMapper alunoEntityMapper) {
        this.turmaEntityMapper = turmaEntityMapper;
        this.alunoEntityMapper = alunoEntityMapper;
    }

    public TurmaAlunoEntity toEntity(TurmaAluno turmaAluno) {
        return new TurmaAlunoEntity(
                turmaAluno.getId(),
                turmaEntityMapper.toEntity(turmaAluno.getTurma()),
                alunoEntityMapper.toEntity(turmaAluno.getAluno())
        );
    }
}