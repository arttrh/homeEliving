package ecommerce.api.home.living.senai.dto.error;

import java.time.LocalDateTime;

public record RegraNegocio(
        LocalDateTime timestamp,
        Integer status,
        String erro,
        String mensagem,
        String caminho
) {

    public RegraNegocio(LocalDateTime timestamp, Integer status, String erro, String mensagem, String caminho) {
        this.timestamp = timestamp;
        this.status = status;
        this.erro = erro;
        this.mensagem = mensagem;
        this.caminho = caminho;
    }
}
