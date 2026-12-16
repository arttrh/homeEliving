package ecommerce.api.home.living.senai.dto.usuario.response;

import ecommerce.api.home.living.senai.dto.usuario.request.UserUpdateDTO;
import ecommerce.api.home.living.senai.model.enums.PerfilAcesso;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;

public record UserDetailsDTO(
        Long id,
        String nome,
        String email,
        PerfilAcesso perfil,
        boolean ativo
) {
    public UserDetailsDTO(UsuarioCliente userSave) {
        this(
                userSave.getId(),
                userSave.getNome(),
                userSave.getEmail(),
                userSave.getPerfil(),
                userSave.isAtivo()
        );
    }

    public UserDetailsDTO(UserUpdateDTO dto){
        this(
                dto.id(),
                dto.nome(),
                dto.email(),
                dto.acesso(),
                true
        );
    }
}
