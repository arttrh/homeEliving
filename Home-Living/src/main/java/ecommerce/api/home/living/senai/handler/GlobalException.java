package ecommerce.api.home.living.senai.handler;

import ecommerce.api.home.living.senai.handler.exception.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(NameIsNull.class)
    public ResponseEntity<String> tratarNomeNull(NameIsNull name){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(name.getMessage());
    }

    @ExceptionHandler(EmailInvalid.class)
    public ResponseEntity<String> tratarEmailInvalid(EmailInvalid emailInvalid){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(emailInvalid.getCause().getMessage());
    }

    @ExceptionHandler(PasswordInvalid.class)
    public ResponseEntity<String> tratarPasswordInvalid(PasswordInvalid passwordInvalid){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(passwordInvalid.getMessage());
    }

    @ExceptionHandler(PasswordInvalidationMinRequirements.class)
    public ResponseEntity<String> tratarPasswordInvalid(PasswordInvalidationMinRequirements passwordInvalidationMinRequirements){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(passwordInvalidationMinRequirements.getMessage());
    }

    @ExceptionHandler(TokenInvalidException.class)
    public ResponseEntity<String> handlerTokenInvalido(TokenInvalidException tokenInvalidException){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(tokenInvalidException.getMessage());
    }

    @ExceptionHandler(EmailDuplicadoException.class)
    public ResponseEntity<String> tratarEmailDuplicado(EmailDuplicadoException emailDuplicadoException){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(emailDuplicadoException.getMessage());
    }

    @ExceptionHandler(FluxoError.class)
    public ResponseEntity<String> tratarFluxo(FluxoError fluxoError){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(fluxoError.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Map<String, String>> tratarForbidden(AccessDeniedException access){
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("Erro", "Acesso negado"));
    }
}
