CREATE TABLE turmas(
    id              BIGINT NOT NULL AUTO_INCREMENT,
    nome_turma      VARCHAR(100) NOT NULL,
    turno           VARCHAR(20) NOT NULL,
    ano             INT NOT NULL,
    semestre        INT NOT NULL,

    PRIMARY KEY(id)
);