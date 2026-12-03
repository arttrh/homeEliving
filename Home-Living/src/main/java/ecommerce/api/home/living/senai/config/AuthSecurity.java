package ecommerce.api.home.living.senai.config;

import ecommerce.api.home.living.senai.dto.usuario.request.UserLogin;
import ecommerce.api.home.living.senai.handler.exception.EmailDuplicadoException;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import ecommerce.api.home.living.senai.repository.UsuarioClienRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class AuthSecurity implements UserDetailsService {
    private final UsuarioClienRepository repository;
    private final PasswordEncoder encoder;
    private final TokenService service;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return repository.findByEmail(email).orElseThrow();
    }

    public TokenDTO logar(UserLogin login) throws EmailDuplicadoException {
        try {
            UsuarioCliente usuarioCliente = repository.findByEmail(login.email()).orElseThrow();
            if (!usuarioCliente.getEmail().contains("@")){
                throw new BadCredentialsException("Credenciais invalida");
            }
            boolean senhaCorreta = encoder.matches(login.password(), usuarioCliente.getPassword());
            if (!senhaCorreta){
                throw new BadCredentialsException("Credenciais invalida");
            }
            return service.logar(usuarioCliente);
        } catch (EmailDuplicadoException email){
            throw new BadCredentialsException("Credenciais invalida");
        }
    }
}
