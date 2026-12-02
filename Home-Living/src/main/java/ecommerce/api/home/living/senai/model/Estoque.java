package ecommerce.api.home.living.senai.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table (name = "estoques")
@Getter
public class Estoque {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JoinColumn(name = "id_produto")
    @OneToOne(fetch = FetchType.LAZY)
    private Produto idProduto;
    private int quantidade;

    public Estoque(int quantidade ){
        if (quantidade <= 0){
            throw new RuntimeException("Erro, quantidade é menor que o permitido");
        }
        this.quantidade = quantidade;
    }
}

