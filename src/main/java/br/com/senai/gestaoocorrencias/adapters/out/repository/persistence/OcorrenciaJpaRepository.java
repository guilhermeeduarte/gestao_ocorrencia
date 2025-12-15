package br.com.senai.gestaoocorrencias.adapters.out.repository.persistence;

import br.com.senai.gestaoocorrencias.adapters.out.repository.entity.OcorrenciaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface OcorrenciaJpaRepository extends JpaRepository<OcorrenciaEntity, Long> {
    Page<OcorrenciaEntity> findAll(Pageable pageable);

    @Query("SELECT o FROM OcorrenciaEntity o WHERE " +
            "(:alunoId IS NULL OR o.aluno.id = :alunoId) AND " +
            "(:turmaId IS NULL OR o.turma.id = :turmaId) AND " +
            "(:categoriaId IS NULL OR o.categoria.id = :categoriaId) AND " +
            "(:tipoId IS NULL OR o.tipo.id = :tipoId) AND " +
            "(:dataInicio IS NULL OR o.data >= :dataInicio) AND " +
            "(:dataFim IS NULL OR o.data <= :dataFim)")
    Page<OcorrenciaEntity> findByFiltros(
            @Param("alunoId") Long alunoId,
            @Param("turmaId") Long turmaId,
            @Param("categoriaId") Long categoriaId,
            @Param("tipoId") Long tipoId,
            @Param("dataInicio") LocalDate dataInicio,
            @Param("dataFim") LocalDate dataFim,
            Pageable pageable
    );

    List<OcorrenciaEntity> findByAlunoId(Long alunoId);

    Page<OcorrenciaEntity> findByProfessorId(Long professorId, Pageable pageable);
}