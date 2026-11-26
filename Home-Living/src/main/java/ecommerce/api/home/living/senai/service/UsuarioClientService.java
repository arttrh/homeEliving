package ecommerce.api.home.living.senai.service;

import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import ecommerce.api.home.living.senai.repository.UsuarioClienRepository;
import ecommerce.api.home.living.senai.service.validation.NameValidated;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioClientService {
    private final NameValidated nameValidated;
    private final PasswordEncoder passwordEncoder;
    private final UsuarioClienRepository repository;

    public UsuarioClientService(NameValidated nameValidated, PasswordEncoder passwordEncoder, UsuarioClienRepository repository) {
        this.nameValidated = nameValidated;
        this.passwordEncoder = passwordEncoder;
        this.repository = repository;
    }

    @Transactional
    public UsuarioCliente cadastrar(String nome, String email, String senha) {

    }
}
