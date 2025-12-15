package br.com.senai.gestaoocorrencias.application.ports.out;

import br.com.senai.gestaoocorrencias.application.core.domain.model.Turma;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface TurmaRepository {
    Turma save(Turma turma);

    Optional<Turma> findById(Long id);

    Page<Turma> findAll(Pageable pageable);
}