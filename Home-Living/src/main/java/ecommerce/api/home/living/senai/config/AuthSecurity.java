package ecommerce.api.home.living.senai.config;

import ecommerce.api.home.living.senai.repository.UsuarioClienRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@Configuration
@RequiredArgsConstructor
public class AuthSecurity implements UserDetailsService {
    private final UsuarioClienRepository repository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        if (email.isBlank()) {
            throw new UsernameNotFoundException("Usuario não encontrado");
        }
        return repository.findByEmail(email).orElseThrow();
    }
}
