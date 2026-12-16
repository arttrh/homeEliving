package ecommerce.api.home.living.senai.config;

import ecommerce.api.home.living.senai.model.enums.PerfilAcesso;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.util.Arrays;
import java.util.List;

@EnableMethodSecurity
@Configuration
@EnableWebSecurity
public class SpringSecurity {
    private final SecurityFilter filter;

    public SpringSecurity(SecurityFilter filter) {
        this.filter = filter;
    }

    @Value("${spring.cors.allowed-origins}")
    private String allowedOrigins;

    @Qualifier("handlerExceptionResolver")
    @Autowired
    private HandlerExceptionResolver resolver;

    @Bean
    public PasswordEncoder encoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        return http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfiguration()))
                .exceptionHandling(ex ->
                        ex.accessDeniedHandler((request, response, accessDeniedException) ->
                                resolver.resolveException(request, response, null, accessDeniedException))
                                .authenticationEntryPoint((request, response, authException) ->
                                        resolver.resolveException(request, response, null, authException)
                                ))

                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth.requestMatchers(
                                "/login", "/user/cadastrar"
                        ).permitAll()
                        // ROTA USUARIO
                        .requestMatchers(HttpMethod.PUT, "/user/ativar")
                        .hasRole(PerfilAcesso.ADMIN.name())
                        .requestMatchers(HttpMethod.GET, "/user/listar")
                        .hasRole(PerfilAcesso.ADMIN.name())
                        .requestMatchers(HttpMethod.POST, "/user/atualizar")
                        .hasRole(PerfilAcesso.USUARIO.name())
                        .requestMatchers(HttpMethod.DELETE, "/user/delete")
                        .hasRole(PerfilAcesso.ADMIN.name())
                        .requestMatchers(HttpMethod.GET, "/user/buscar")
                        .hasRole(PerfilAcesso.ADMIN.name())
                        .requestMatchers("/error").permitAll()
                        //ROTA PRODUTO
                        .anyRequest().authenticated()).build();
    }

    @Bean
    public CorsConfigurationSource corsConfiguration() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOriginPatterns(Arrays.asList(allowedOrigins.split(",")));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
        config.setAllowedHeaders(List.of("Authorization", "Content-Type", "Accept", "Origin"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}
