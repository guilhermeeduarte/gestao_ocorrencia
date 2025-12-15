CREATE TABLE ocorrencias(
    id              BIGINT NOT NULL AUTO_INCREMENT,
    turma_id        BIGINT NOT NULL,
    aluno_id        BIGINT NOT NULL,
    professor_id    BIGINT NOT NULL,
    data            DATE NOT NULL,
    hora            TIME NOT NULL,
    categoria       VARCHAR(50) NOT NULL,
    tipo            VARCHAR(50) NOT NULL,
    descricao       VARCHAR(250) NOT NULL,

    PRIMARY KEY(id),
    CONSTRAINT fk_ocorrencias_turma_id FOREIGN KEY(turma_id) REFERENCES turmas(id),
    CONSTRAINT fk_ocorrencias_aluno_id FOREIGN KEY(aluno_id) REFERENCES alunos(id),
    CONSTRAINT fk_ocorrencias_professor_id FOREIGN KEY(professor_id) REFERENCES usuarios(id)
);