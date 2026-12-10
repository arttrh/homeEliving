package ecommerce.api.home.living.senai.service.validation;

import ecommerce.api.home.living.senai.repository.UsuarioClienRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ValidarEmail {
    private final UsuarioClienRepository repository;

//    public void validarEmailJaCadastrado(UserCreateDTO emailDTO){
//        if (repository.existByEmail(emailDTO.email())){
//            throw new EmailDuplicadoException("Email duplicado");
//        }
//    }
}
