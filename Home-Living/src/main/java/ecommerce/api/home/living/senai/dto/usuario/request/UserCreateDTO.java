package ecommerce.api.home.living.senai.dto.usuario.request;

import ecommerce.api.home.living.senai.model.enums.PerfilAcesso;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserCreateDTO(
        @NotBlank(message = "Nome não pode ser nulo")
        String nome,
        @Email
        @NotBlank(message = "Email não pode ser nulo")
        @Size(min = 2, max = 65)
        String email,
        @NotBlank
        @Size(min = 2, max = 8, message = "O tamanho deve conter entre 2 ou 8")
        String password,
        @NotNull(message = "Perfil não pode ser nulo")
        PerfilAcesso acesso
) {
}
