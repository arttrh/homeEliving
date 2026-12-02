CREATE TABLE estoques(
id BIGINT AUTO_INCREMENT NOT NULL PRIMARY KEY,
id_produto BIGINT NOT NULL,
quantidade INT NOT NULL,
    FOREIGN KEY (id_produto)
                    REFERENCES produtos(id)
);