package br.com.senai.gestaoocorrencias.adapters.out.repository.persistence;

import br.com.senai.gestaoocorrencias.adapters.out.repository.entity.TurmaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TurmaJpaRepository extends JpaRepository<TurmaEntity, Long> {
    Page<TurmaEntity> findAll(Pageable pageable);
}