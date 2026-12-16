package ecommerce.api.home.living.senai.model;

import ecommerce.api.home.living.senai.handler.exception.NameIsNull;
import ecommerce.api.home.living.senai.handler.exception.ValueIvalidad;
import jakarta.persistence.*;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "produtos")
@Getter
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nome_produto", nullable = false)
    private String nomeProduto;
    @Column(name = "valor_produto", nullable = false)
    private BigDecimal valorProduto;
    @Column(name = "tipo_produto", nullable = false, length = 100)
    private String tipoProduto;
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "idProduto")
    private Estoque idEstoque;

    public Produto(
            String nomeProduto,
            BigDecimal valorProduto,
            String tipoProduto) {
        this.nomeProduto = validarNomeProduto(nomeProduto);
        this.valorProduto = validarValorProduto(valorProduto);
        this.tipoProduto = tipoProduto;
    }

    public Produto() {
    }

    private String validarNomeProduto(String nome) {
        List<String> list = List.of(
                "@",
                "#",
                "$"
        );
        int MIN_CHARACTER_PRODUCT = 2;
        if (nome == null || nome.isBlank()) {
            throw new NameIsNull("Nome é invalido");
        }
        boolean validarName = nome.length() < MIN_CHARACTER_PRODUCT;
        if (validarName) {
            throw new ValueIvalidad("Valor invalido");
        }
        return nome;
    }

    private BigDecimal validarValorProduto(BigDecimal valorProduto) {
        return null;
    }
}
