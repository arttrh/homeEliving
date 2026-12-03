package ecommerce.api.home.living.senai.controller;

import ecommerce.api.home.living.senai.config.AuthSecurity;
import ecommerce.api.home.living.senai.config.TokenDTO;
import ecommerce.api.home.living.senai.dto.usuario.request.UserLogin;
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
    private final AuthSecurity security;
    private final AuthenticationManager authenticationManager;

    @PostMapping
    public ResponseEntity<TokenDTO> login(@RequestBody @Valid UserLogin dto){
        var authUserLogin = new UsernamePasswordAuthenticationToken(
                dto.email(),
                dto.password()
        );
        Authentication authentication = authenticationManager.authenticate(authUserLogin);
        var user = (UserLogin) authentication.getPrincipal();
        if (user != null) {
            TokenDTO token = security.logar(user);
            return ResponseEntity.ok(token);
        }
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }
}
