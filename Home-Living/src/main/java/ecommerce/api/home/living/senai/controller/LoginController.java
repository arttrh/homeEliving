package ecommerce.api.home.living.senai.controller;

import ecommerce.api.home.living.senai.config.AuthSecurity;
import ecommerce.api.home.living.senai.config.AuthService;
import ecommerce.api.home.living.senai.config.TokenDTO;
import ecommerce.api.home.living.senai.dto.usuario.request.UserLogin;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
@RequiredArgsConstructor
public class LoginController {
    private final AuthService service;

    @PostMapping
    public ResponseEntity<TokenDTO> login(@RequestBody @Valid UserLogin dto){
        return ResponseEntity.ok(service.logar(dto));
    }
}
