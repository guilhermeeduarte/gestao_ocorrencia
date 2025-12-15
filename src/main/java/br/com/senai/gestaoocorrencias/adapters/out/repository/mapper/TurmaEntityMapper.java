package br.com.senai.gestaoocorrencias.adapters.out.repository.mapper;

import br.com.senai.gestaoocorrencias.adapters.out.repository.entity.TurmaEntity;
import br.com.senai.gestaoocorrencias.application.core.domain.model.Turma;
import org.springframework.stereotype.Component;

@Component
public class TurmaEntityMapper {
    public TurmaEntity toEntity(Turma turma) {
        return new TurmaEntity(
                turma.getId(),
                turma.getNomeTurma(),
                turma.getTurno(),
                turma.getAno(),
                turma.getSemestre()
        );
    }

    public Turma toDomain(TurmaEntity entity) {
        return new Turma(
                entity.getId(),
                entity.getNomeTurma(),
                entity.getTurno(),
                entity.getAno(),
                entity.getSemestre()
        );
    }
}