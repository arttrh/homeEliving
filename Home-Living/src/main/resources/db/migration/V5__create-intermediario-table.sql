CREATE TABLE itens_pedidos(
    id BIGINT AUTO_INCREMENT NOT NULL PRIMARY KEY,
    id_pedido BIGINT NOT NULL,
    id_produto BIGINT NOT NULL,
    quantidade INT NOT NULL,
    preco_unitario DECIMAL(19, 2) NOT NULL,

    FOREIGN KEY (id_pedido)
                          REFERENCES pedidos(id),
    FOREIGN KEY (id_produto)
                          REFERENCES produtos(id)
)