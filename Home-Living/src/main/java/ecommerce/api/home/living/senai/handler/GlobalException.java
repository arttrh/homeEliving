package ecommerce.api.home.living.senai.handler;

import ecommerce.api.home.living.senai.dto.error.AuthorizationDenia;
import ecommerce.api.home.living.senai.dto.error.RegraNegocio;
import ecommerce.api.home.living.senai.handler.exception.*;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.coyote.Response;
import org.springframework.boot.webmvc.autoconfigure.error.BasicErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(TokenInvalidException.class)
    public ResponseEntity<String> handlerTokenInvalido(TokenInvalidException tokenInvalidException) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(tokenInvalidException.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<AuthorizationDenia> tratarForbidden(
            AccessDeniedException ex,
            HttpServletRequest request) {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime local = LocalDateTime.now();
        AuthorizationDenia auth = new AuthorizationDenia(
                local.format(format),
                "Voce não tem acesso",
                HttpStatus.FORBIDDEN.value(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(auth);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handlerValidation(MethodArgumentNotValidException mtd) {
        Map<String, String> errors = new HashMap<>();
        mtd.getBindingResult().getFieldErrors()
                .forEach(e -> errors.put(e.getField(), e.getDefaultMessage()));
        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler({FluxoError.class,
            EmailDuplicadoException.class,
            PasswordInvalid.class,
            NameIsNull.class})
    public ResponseEntity<RegraNegocio> tratarRegraDeNegocio(RuntimeException ex, HttpServletRequest reque){
        RegraNegocio regra = new RegraNegocio(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Erro regra de negocio",
                ex.getMessage(),
                reque.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(regra);
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<String> tratarUserNameNotFound(UsernameNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
    }
}
