package ecommerce.api.home.living.senai.model.ecommerce;

import ecommerce.api.home.living.senai.model.ecommerce.pedido.Pedido;
import ecommerce.api.home.living.senai.model.ecommerce.produto.Produto;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "itens_pedidos")
public class ItensPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    @JoinColumn(name = "id_pedido")
    @ManyToOne(fetch = FetchType.LAZY)
    private Pedido idPedido;
    @JoinColumn(name = "id_produto")
    @ManyToOne(fetch = FetchType.LAZY)
    private Produto idProduto;
    @Column(name = "quantidade", nullable = false)
    private int quantidade;
    @Column(name = "preco_unitario", nullable = false)
    private BigDecimal precoUnitario;

    public ItensPedido(int quantidade, BigDecimal precoUnitario) {
        if (quantidade <= 0) {
            throw new RuntimeException("Valor Invalido!");
        }
        this.quantidade = quantidade;
        if (precoUnitario.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Valor Invalido!");
        }

        this.precoUnitario = precoUnitario;
    }

    public ItensPedido() {
    }
}
