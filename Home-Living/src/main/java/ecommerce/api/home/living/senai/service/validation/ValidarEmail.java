package ecommerce.api.home.living.senai.service.validation;

import ecommerce.api.home.living.senai.dto.usuario.request.UserCreateDTO;
import ecommerce.api.home.living.senai.dto.usuario.request.UserUpdateDTO;
import ecommerce.api.home.living.senai.handler.exception.EmailDuplicadoException;
import ecommerce.api.home.living.senai.handler.exception.EmailInvalid;
import ecommerce.api.home.living.senai.repository.UsuarioClienRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.regex.Pattern;

@RequiredArgsConstructor
@Component
public class ValidarEmail {
    private final UsuarioClienRepository repository;
    private static final Pattern LABEL = Pattern.compile("^[a-zA-Z0-9]([a-zA-Z0-9-]{0,61}[a-zA-Z0-9])?$");

//    public void validarEmailJaCadastrado(UserCreateDTO userCreateDTO){
//        if (repository.existByEmail(userCreateDTO.email())){
//            throw new EmailDuplicadoException("Email duplicado");
//        }
//    }

    public static boolean dominioValido(String dominio){
        if (dominio == null || dominio.length() > 253){
            return false;
        }
        String[] labels = dominio.split("\\.", -1); // -1: mantém labels vazios no final, para a regex reprová-los.
        if (labels.length < 2){
            return false;
        }
        for (String label : labels){
            if (!LABEL.matcher(label).matches()){
                return false;
            }
        }
        return true;
    }

    public static boolean emailValido(String email){
        if (email == null || email.isBlank()){
            throw new EmailInvalid("Email é invalido verifique se é nulo ou se não contem o @");
        }
        String[] partes = email.split("@", -1);
        if (partes.length != 2){
            throw new EmailInvalid("Caracteres invalido no email");
        }
        String local = partes[0];
        if (local.isEmpty() || local.length() > 64){
            throw new EmailInvalid("Email grande de mais");
        }
        return dominioValido(partes[1]);
    }
}
