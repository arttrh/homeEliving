package ecommerce.api.home.living.senai.service;

import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import ecommerce.api.home.living.senai.repository.UsuarioClienRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioClientService {
    private final UsuarioCliente usuarioCliente;
    private final UsuarioClienRepository repository;

    public UsuarioClientService(
            UsuarioCliente usuarioClient,
            UsuarioClienRepository repository){
        this.usuarioCliente = usuarioClient;
        this.repository = repository;
    }

    @Transactional
    public UsuarioCliente cadastrar(){
        UsuarioCliente usuarioCliente = new UsuarioCliente();
        return repository.save(usuarioCliente);
    }

    public List<UsuarioCliente> buscarTodos(){
        return repository.findAll();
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
