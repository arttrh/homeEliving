package ecommerce.api.home.living.senai.handler;

import ecommerce.api.home.living.senai.handler.exception.*;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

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
}
