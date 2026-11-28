package ecommerce.api.home.living.senai.dto.usuario.response;

import ecommerce.api.home.living.senai.model.user.UsuarioCliente;

public record UserDetailsDTO(
        Long id,
        String nome,
        String email
) {
    public UserDetailsDTO(UsuarioCliente userSave) {
        this(
                userSave.getId(),
                userSave.getNome(),
                userSave.getEmail()
        );
    }
}
