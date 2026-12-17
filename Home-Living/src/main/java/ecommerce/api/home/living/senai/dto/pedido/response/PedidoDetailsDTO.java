package ecommerce.api.home.living.senai.dto.pedido.response;

import ecommerce.api.home.living.senai.model.enums.pedido.StatusEnumPedido;

import java.time.LocalDateTime;

public record PedidoDetailsDTO(
        Long idUser,
        Long idPedido,
        LocalDateTime dataCriacao,
        StatusEnumPedido status
) {
}
