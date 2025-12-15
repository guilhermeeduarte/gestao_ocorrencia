package br.com.senai.gestaoocorrencias.application.ports.out;

import br.com.senai.gestaoocorrencias.application.core.domain.model.Ocorrencia;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface OcorrenciaRepository {
    Ocorrencia save(Ocorrencia ocorrencia);

    Optional<Ocorrencia> findById(Long id);

    Page<Ocorrencia> findAll(Pageable pageable);

    Page<Ocorrencia> findByFiltros(Long alunoId, Long turmaId, Long categoriaId, Long tipoId, LocalDate dataInicio, LocalDate dataFim, Pageable pageable);

    List<Ocorrencia> findByAlunoId(Long alunoId);

    Page<Ocorrencia> findByProfessorId(Long professorId, Pageable pageable);
}