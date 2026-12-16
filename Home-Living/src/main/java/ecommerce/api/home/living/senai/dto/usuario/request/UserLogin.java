package ecommerce.api.home.living.senai.dto.usuario.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserLogin(
        @NotBlank(message = "Email não pode ser nulo")
        @Size(min = 2, max = 65)
        @Email
        String email,
        @NotBlank
        @Size(min = 2, max = 8)
        String password
) {
}
