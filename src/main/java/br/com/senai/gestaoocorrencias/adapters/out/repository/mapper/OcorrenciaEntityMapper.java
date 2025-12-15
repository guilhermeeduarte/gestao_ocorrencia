package br.com.senai.gestaoocorrencias.adapters.out.repository.mapper;

import br.com.senai.gestaoocorrencias.adapters.out.repository.entity.OcorrenciaEntity;
import br.com.senai.gestaoocorrencias.application.core.domain.model.Ocorrencia;
import org.springframework.stereotype.Component;

@Component
public class OcorrenciaEntityMapper {

    private final TurmaEntityMapper turmaEntityMapper;
    private final AlunoEntityMapper alunoEntityMapper;
    private final UsuarioEntityMapper usuarioEntityMapper;

    public OcorrenciaEntityMapper (TurmaEntityMapper turmaEntityMapper, AlunoEntityMapper alunoEntityMapper, UsuarioEntityMapper usuarioEntityMapper) {
        this.turmaEntityMapper = turmaEntityMapper;
        this.alunoEntityMapper = alunoEntityMapper;
        this.usuarioEntityMapper = usuarioEntityMapper;
    }

    public OcorrenciaEntity toEntity(Ocorrencia ocorrencia) {
        return new OcorrenciaEntity(
                ocorrencia.getId(),
                turmaEntityMapper.toEntity(ocorrencia.getTurma()),
                alunoEntityMapper.toEntity(ocorrencia.getAluno()),
                usuarioEntityMapper.toEntity(ocorrencia.getProfessor()),
                ocorrencia.getData(),
                ocorrencia.getHora(),
                ocorrencia.getCategoria(),
                ocorrencia.getTipo(),
                ocorrencia.getDescricao()
        );
    }
}