package ecommerce.api.home.living.senai.repository;

import ecommerce.api.home.living.senai.model.ecommerce.pedido.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
