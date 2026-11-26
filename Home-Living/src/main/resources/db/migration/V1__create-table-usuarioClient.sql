CREATE TABLE usuario_client
(
    id    BIGINT AUTO_INCREMENT NOT NULL PRIMARY KEY,
    nome  VARCHAR(100)          NOT NULL,
    email VARCHAR(150)          NOT NULL UNIQUE,
    senha VARCHAR(255)          NOT NULL UNIQUE,
    ativo BOOLEAN               NOT NULL DEFAULT TRUE
);

