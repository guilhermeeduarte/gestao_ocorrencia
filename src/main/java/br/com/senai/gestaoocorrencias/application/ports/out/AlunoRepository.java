package br.com.senai.gestaoocorrencias.application.ports.out;

import br.com.senai.gestaoocorrencias.application.core.domain.model.Aluno;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface AlunoRepository {
    Aluno save(Aluno aluno);

    Optional<Aluno> findById(Long id);

    Page<Aluno> findAll(Pageable pageable);
}