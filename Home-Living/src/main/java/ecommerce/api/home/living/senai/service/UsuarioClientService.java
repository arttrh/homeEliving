package ecommerce.api.home.living.senai.service;

import ecommerce.api.home.living.senai.dto.usuario.request.UserCreateDTO;
import ecommerce.api.home.living.senai.dto.usuario.response.UserDetailsDTO;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import ecommerce.api.home.living.senai.repository.UsuarioClienRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioClientService {
    private final UsuarioCliente usuarioCliente;
    private final UsuarioClienRepository repository;
    private final PasswordEncoder encoder;

    public UsuarioClientService(
            UsuarioCliente usuarioClient,
            UsuarioClienRepository repository,
            PasswordEncoder encoder){
        this.usuarioCliente = usuarioClient;
        this.repository = repository;
        this.encoder = encoder;
    }

    @Transactional
    public UserDetailsDTO cadastrar(UserCreateDTO dto){
        String senhaCriptografada = encoder.encode(dto.senha());
        UsuarioCliente userSave = new UsuarioCliente(
                dto.nome(),
                dto.email(),
                senhaCriptografada
        );
        repository.save(userSave);
        return new UserDetailsDTO(userSave);
    }

    public List<UsuarioCliente> buscarTodosUsuariosAtivos(){
        return repository.findAll()
                .stream()
                .filter(UsuarioCliente::getUsuarioAtivo)
                .toList();
    }

    public List<UsuarioCliente> buscarTodosUsuariosInativos(){
        return repository.findAll()
                .stream()
                .filter(UsuarioCliente::getUsuarioInativo)
                .toList();
    }

    public UsuarioCliente buscarPeloId(Long id){
        return repository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuario não existe"));
    }

    public void atualizarUsuario(Long id, UsuarioCliente usuarioCliente){
        repository.findById(id).orElseThrow(() -> new RuntimeException("Usuario não existe"));
        usuarioCliente.atualizarUser(usuarioCliente);
    }

    public void deletarUsuario(Long id) {
        repository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuario não encontrado"));
        usuarioCliente.desativarUser();
    }
}
