package br.com.senai.gestaoocorrencias.adapters.out.repository.mapper;

import br.com.senai.gestaoocorrencias.adapters.out.repository.entity.AlunoEntity;
import br.com.senai.gestaoocorrencias.application.core.domain.model.Aluno;
import org.springframework.stereotype.Component;

@Component
public class AlunoEntityMapper {
    public AlunoEntity toEntity(Aluno aluno) {
        return new AlunoEntity(
                aluno.getId(),
                aluno.getFoto(),
                aluno.getNome(),
                aluno.getDataNascimento()
        );
    }

    public Aluno toDomain(AlunoEntity entity) {
        return new Aluno(
                entity.getId(),
                entity.getFoto(),
                entity.getNome(),
                entity.getDataNascimento()
        );
    }
}