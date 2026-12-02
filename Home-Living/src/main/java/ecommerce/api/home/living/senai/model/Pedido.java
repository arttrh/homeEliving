package ecommerce.api.home.living.senai.model;

import ecommerce.api.home.living.senai.handler.exception.ValueIvalidad;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.cglib.core.Local;
import tools.jackson.databind.DatabindException;

import javax.naming.spi.Resolver;
import java.math.BigDecimal;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

@Entity
@Table(name = "pedidos")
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

    public Pedido(BigDecimal valorTotal) {
        this.valorTotal = valorTotal(valorTotal);

    }

    public BigDecimal valorTotal(BigDecimal valorTotal){
        if (valorTotal == null || valorTotal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValueIvalidad("Valor é menor que zero não é possivel adicionar");
        }
        return valorTotal;
    }

    public LocalDateTime validarData(LocalDateTime local) {
        LocalDateTime horarioAtual = LocalDateTime.now();
        String formatoData = "dd/MM/uuuu HH:mm";
        DateTimeFormatter formatD
                = DateTimeFormatter.ofPattern(formatoData)
                .withResolverFields();
        local = LocalDateTime.parse(formatoData, formatD);
        if (local.isAfter(horarioAtual)) {
            throw new DateTimeException("Data invalida");
        }
        return local;
    }
}