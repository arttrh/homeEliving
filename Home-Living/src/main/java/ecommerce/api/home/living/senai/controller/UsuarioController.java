package ecommerce.api.home.living.senai.controller;

import ecommerce.api.home.living.senai.dto.usuario.request.UserCreateDTO;
import ecommerce.api.home.living.senai.dto.usuario.response.UserDetailsDTO;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import ecommerce.api.home.living.senai.service.UsuarioClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioClientService service;

    @PostMapping("/cadastrar")
    public ResponseEntity<UserDetailsDTO> cadastrar(
            @RequestBody @Valid UserCreateDTO dto,
            UriComponentsBuilder uriComponentsBuilder){
        UserDetailsDTO dtoDetails = service.cadastrar(dto);
        URI uri = uriComponentsBuilder.path("/user/{id}").buildAndExpand(dtoDetails.id()).toUri();
        return ResponseEntity.created(uri).body(dtoDetails);
    }

}
