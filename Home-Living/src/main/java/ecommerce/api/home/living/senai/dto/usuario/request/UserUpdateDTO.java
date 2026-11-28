package ecommerce.api.home.living.senai.dto.usuario.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserUpdateDTO(
   @NotBlank
   @Size(min = 2, max = 72)
    String name,
    @NotBlank
    @Email
    @Size(min = 2, max = 150)
    String email
) {
}