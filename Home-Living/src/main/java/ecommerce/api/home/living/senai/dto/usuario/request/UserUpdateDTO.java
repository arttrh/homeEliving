package ecommerce.api.home.living.senai.dto.usuario.request;

import ecommerce.api.home.living.senai.model.enums.PerfilAcesso;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserUpdateDTO(
   @NotNull
   Long id,
   @NotBlank
   @Size(min = 2, max = 72)
    String name,
    @NotBlank
    @Email
    @Size(min = 2, max = 150)
    String email,
   @NotBlank
   @Size(min = 2, max = 8)
   String password,
   PerfilAcesso perfil
) {
    public UserUpdateDTO(UsuarioCliente usuarioCliente){
        this(
                usuarioCliente.getId(),
                usuarioCliente.getUsername(),
                usuarioCliente.getEmail(),
                usuarioCliente.getPassword(),
                usuarioCliente.getPerfil()
        );
    }
}