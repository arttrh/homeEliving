CREATE TABLE estoque(
    id BIGINT AUTO_INCREMENT NOT NULL,
    id_produto BIGINT NOT NULL,
    quantidade INT NOT NULL,
    FOREIGN KEY (id_produto)
                    REFERENCES produto(id)
);

CREATE TABLE produto(
    id BIGINT AUTO_INCREMENT NOT NULL,
    nome VARCHAR(150) NOT NULL,
    valor_produto DECIMAL NOT NULL
)