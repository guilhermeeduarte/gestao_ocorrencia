package br.com.senai.gestaoocorrencias.adapters.out.repository.persistence;

import br.com.senai.gestaoocorrencias.adapters.out.repository.entity.TurmaAlunoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TurmaAlunoJpaRepository extends JpaRepository<TurmaAlunoEntity, Long> {
    List<TurmaAlunoEntity> findByTurmaId(Long turmaId);

    @Query("""
            SELECT i FROM TurmaAlunoEntity i
            WHERE
            i.turma.id = :turmaId
            """)
    List<TurmaAlunoEntity> findAlunosByTurmaId(Long turmaId);

    void deleteByTurmaIdAndAlunoId(Long turmaId, Long alunoId);
}