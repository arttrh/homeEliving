package ecommerce.api.home.living.senai.service;

import ecommerce.api.home.living.senai.dto.usuario.request.UserCreateDTO;
import ecommerce.api.home.living.senai.dto.usuario.response.UserDetailsDTO;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import ecommerce.api.home.living.senai.repository.UsuarioClienRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioClientService {
    private final UsuarioClienRepository repository;
    private final PasswordEncoder encoder;

    @Transactional
    public UserDetailsDTO cadastrar(UserCreateDTO dto){
        String senhaCriptografada = encoder.encode(dto.senha());
        UsuarioCliente userSave = new UsuarioCliente(
                dto.nome(),
                dto.email(),
                senhaCriptografada,
                dto.perfilAcesso()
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
        UsuarioCliente userEncotrado = repository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuario não encontrado"));
        userEncotrado.desativarUser();
    }
}
