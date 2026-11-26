package ecommerce.api.home.living.senai.model;

import ecommerce.api.home.living.senai.handler.exception.ValueIvalidad;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.cglib.core.Local;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Entity
@Table(name = "pedido")
@Getter
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @JoinColumn(name = "id_usuario")
    @ManyToOne(fetch = FetchType.LAZY)
    private UsuarioCliente idUsuario;
    @Column(name = "data_compra", nullable = false)
    private LocalDateTime dataCompra = LocalDateTime.now();
    @Column(name = "valor_total", nullable = false)
    private BigDecimal valorTotal;

    public Pedido(int valorTotal) {
        this.valorTotal = valorTotal(BigDecimal.valueOf(valorTotal));
    }

    public BigDecimal valorTotal(BigDecimal valorTotal){
        if (valorTotal == null || valorTotal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValueIvalidad("Valor é menor que zero não é possivel adicionar");
        }
        return valorTotal;
    }

    public LocalDateTime validarData(LocalDateTime local) {
        String formatoData = "dd/MM/yyyy";
        var formatD = local.format(DateTimeFormatter.ofPattern(formatoData));
        LocalDateTime horarioAtual = LocalDateTime.now();
        if (local.isAfter(horarioAtual) || !local.equals(formatD)) {
        }
        return local;
    }
}