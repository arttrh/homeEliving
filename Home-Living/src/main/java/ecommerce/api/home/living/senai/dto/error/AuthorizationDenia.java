package ecommerce.api.home.living.senai.dto.error;

import java.time.LocalDateTime;

public record AuthorizationDenia(
        String tempo,
        String mensagem,
        Integer statusCode,
        String uri
) {
}
