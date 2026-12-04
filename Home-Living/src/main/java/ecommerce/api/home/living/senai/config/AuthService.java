package ecommerce.api.home.living.senai.config;

import ecommerce.api.home.living.senai.dto.usuario.request.UserLogin;
import ecommerce.api.home.living.senai.handler.exception.EmailDuplicadoException;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import ecommerce.api.home.living.senai.repository.UsuarioClienRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@Configuration
@RequiredArgsConstructor
public class AuthService {
    private final UsuarioClienRepository repository;
    private final TokenService service;
    private final AuthenticationManager manager;

    public TokenDTO logar(UserLogin login) throws UsernameNotFoundException {
        var user = new UsernamePasswordAuthenticationToken(
                login.email(),
                login.password()
        );
        Authentication auth = manager.authenticate(user);
        var userPrincipal = (UsuarioCliente) auth.getPrincipal();
        if (userPrincipal == null){
            throw new UsernameNotFoundException("Usuario não encontrado");
        }
        return service.logar(userPrincipal);
    }
}
