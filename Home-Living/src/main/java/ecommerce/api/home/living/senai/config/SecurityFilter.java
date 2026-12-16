package ecommerce.api.home.living.senai.config;

import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import ecommerce.api.home.living.senai.repository.UsuarioClienRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@RequiredArgsConstructor
@Configuration
public class SecurityFilter extends OncePerRequestFilter {
    private final TokenService service;
    private final UsuarioClienRepository repository;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        String header = request.getHeader("Authorization");
        if (header != null) {
            try {
                if (!header.startsWith("Bearer ")) throw new IllegalArgumentException("Invalido");
                String email = service.validarToken(header.substring(7));
                UsuarioCliente cliente = repository.findByEmail(email).orElseThrow();
                SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(
                        cliente.getEmail(), null, cliente.getAuthorities()
                ));
            } catch (RuntimeException e) {
                response.sendError(401, "Sessão invalida");
                return;
            }
        }
        filterChain.doFilter(request, response);
    }
}
