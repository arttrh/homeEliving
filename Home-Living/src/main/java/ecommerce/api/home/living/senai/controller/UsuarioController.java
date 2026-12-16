package ecommerce.api.home.living.senai.controller;

import ecommerce.api.home.living.senai.dto.usuario.request.UserCreateDTO;
import ecommerce.api.home.living.senai.dto.usuario.request.UserUpdateDTO;
import ecommerce.api.home.living.senai.dto.usuario.response.UserDetailsDTO;
import ecommerce.api.home.living.senai.dto.usuario.response.UserListDTO;
import ecommerce.api.home.living.senai.repository.crud.UserCrudInterface;
import ecommerce.api.home.living.senai.service.UsuarioClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UsuarioController implements UserCrudInterface<
        UserDetailsDTO,
        List<UserListDTO>,
        UserUpdateDTO,
        Void
        > {
    private final UsuarioClientService service;

    @PostMapping("/cadastrar")
    public ResponseEntity<UserDetailsDTO> created(
            @RequestBody @Valid UserCreateDTO dto,
            UriComponentsBuilder uriComponentsBuilder) {
        UserDetailsDTO dtoDetails = service.cadastrar(dto);
        URI uri = uriComponentsBuilder.path("/user/{id}").buildAndExpand(dtoDetails.id()).toUri();
        return ResponseEntity.created(uri).body(dtoDetails);
    }

    @GetMapping("/listar")
    public ResponseEntity<List<UserListDTO>> findAll() {
        log.debug("Passando e buscando users");
        return ResponseEntity.ok(service.buscarTodosUsuarios());
    }

    @GetMapping("/buscar/{id}")
    public ResponseEntity<UserDetailsDTO> findByUser(@PathVariable Long id) {
        service.buscarPeloId(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/atualizar")
    public ResponseEntity<UserDetailsDTO> updateUser(
            @RequestBody @Valid UserUpdateDTO dto) {
        service.atualizarUsuario(dto);
        UserDetailsDTO detailsDTO = new UserDetailsDTO(dto);
        return ResponseEntity.ok().body(detailsDTO);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deletarUsuario(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/ativar/{id}")
    public ResponseEntity<Void> ativarUser(@PathVariable Long id) {
        service.ativarUsuario(id);
        return ResponseEntity.ok().build();
    }
}
