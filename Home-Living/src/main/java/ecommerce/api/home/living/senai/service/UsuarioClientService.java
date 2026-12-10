package ecommerce.api.home.living.senai.service;

import ecommerce.api.home.living.senai.dto.usuario.request.UserCreateDTO;
import ecommerce.api.home.living.senai.dto.usuario.request.UserUpdateDTO;
import ecommerce.api.home.living.senai.dto.usuario.response.UserDetailsDTO;
import ecommerce.api.home.living.senai.dto.usuario.response.UserListDTO;
import ecommerce.api.home.living.senai.handler.exception.FluxoError;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import ecommerce.api.home.living.senai.repository.UsuarioClienRepository;
import ecommerce.api.home.living.senai.service.validation.ValidarEmail;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@CacheConfig(cacheNames = "usuario")
public class UsuarioClientService {
    private final UsuarioClienRepository repository;
    private final PasswordEncoder encoder;

    @Transactional
    public UserDetailsDTO cadastrar(UserCreateDTO dto){
        ValidarEmail.emailValido(dto.email());
        String senhaCriptografada = encoder.encode(dto.password());
        UsuarioCliente userSave = new UsuarioCliente(
                dto.nome(),
                dto.email(),
                senhaCriptografada,
                dto.perfilAcesso()
        );
        repository.save(userSave);
        return new UserDetailsDTO(userSave);
    }

    public List<UserListDTO> buscarTodosUsuarios(){
        return repository.findAll()
                .stream()
                .map(UserListDTO::new)
                .toList();
    }

    @Cacheable(key = "#id")
    public UserDetailsDTO buscarPeloId(Long id){
       UsuarioCliente user = repository.findById(id).orElseThrow(
                () -> new UsernameNotFoundException("Usuario não existe"));
       return new UserDetailsDTO(user);
    }

    @Cacheable(key = "#dto.id")
    @Transactional
    public void atualizarUsuario(UserUpdateDTO dto){
       UsuarioCliente usuarioCliente = repository.findById(dto.id())
                .orElseThrow(() -> new UsernameNotFoundException("Usuario não existe"));
       if (!usuarioCliente.isAtivo()){
           throw new FluxoError("Usuario inativo no sistema");
       }
        ValidarEmail.emailValido(dto.email());
        String senhaCriptografada = encoder.encode(dto.password());
        UsuarioCliente usuarioSalvo = new UsuarioCliente(
                dto.id(),
                dto.name(),
                dto.email(),
                senhaCriptografada,
                dto.perfil());
        usuarioSalvo.atualizarUser(dto);
        repository.save(usuarioSalvo);
    }

    @CacheEvict(key = "#id")
    @Transactional
    public void deletarUsuario (Long id) {
        UsuarioCliente userEncotrado = repository.findById(id).orElseThrow(
                () -> new UsernameNotFoundException("Usuario não encontrado"));
        userEncotrado.desativarUser(id);
        if (!userEncotrado.isAtivo()){
            throw new FluxoError("Usuario já esta ativo no sistema");
        }
        repository.save(userEncotrado);
    }

    @CacheEvict(key = "#id")
    @Transactional
    public void ativarUsuario(Long id){
        UsuarioCliente userEncotrado = repository.findById(id).orElseThrow(
                () -> new UsernameNotFoundException("Usuario não encontrado"));
        if (userEncotrado.isAtivo()){
            throw new FluxoError("Usuario já esta ativo no sistema");
        }
        userEncotrado.ativarUsuario(id);
        repository.save(userEncotrado);
    }
}
