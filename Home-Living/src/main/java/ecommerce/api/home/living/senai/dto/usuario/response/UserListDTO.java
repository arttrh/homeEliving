package ecommerce.api.home.living.senai.dto.usuario.response;

import ecommerce.api.home.living.senai.model.enums.PerfilAcesso;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;

public record UserListDTO(
        Long id,
        String nome,
        String email,
        PerfilAcesso perfil,
        boolean ativo
) {
    public UserListDTO(UsuarioCliente usuarioCliente) {
        this(
                usuarioCliente.getId(),
                usuarioCliente.getNome(),
                usuarioCliente.getEmail(),
                usuarioCliente.getPerfil(),
                usuarioCliente.isAtivo()
        );
    }
}
