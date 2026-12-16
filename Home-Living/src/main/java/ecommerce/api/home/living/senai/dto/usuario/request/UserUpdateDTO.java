package ecommerce.api.home.living.senai.dto.usuario.request;

import ecommerce.api.home.living.senai.model.enums.PerfilAcesso;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserUpdateDTO(
        @NotNull(message = "Id não pode ser nulo")
        Long id,
        @Size(min = 2, max = 72)
        @NotBlank(message = "Nome não pode ser nulo")
        String nome,
        @Email
        @Size(min = 2, max = 150)
        @NotBlank(message = "Email não pode ser nulo")
        String email,
        @NotNull(message = "Perfil não pode ser nulo")
        PerfilAcesso acesso
) {
}