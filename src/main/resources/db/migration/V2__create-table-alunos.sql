CREATE TABLE alunos(
    id                  BIGINT NOT NULL AUTO_INCREMENT,
    foto                VARCHAR(255),
    nome                VARCHAR(100) NOT NULL,
    data_nascimento     DATE NOT NULL,

    PRIMARY KEY(id)
);