package ecommerce.api.home.living.senai.config;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import ecommerce.api.home.living.senai.handler.exception.TokenInvalidException;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;

@Service
public class TokenService {

    @Value("${JWT_SECRET}")
    private String valueToken;

    public TokenDTO logar(UsuarioCliente usuario){
        try {
            Algorithm algorithm = Algorithm.HMAC256(valueToken);
            String token = JWT.create()
                    .withIssuer("Home_living")
                    .withSubject(usuario.getEmail())
                    .withClaim("id", usuario.getId())
                    .withClaim("Perfil", usuario.getPerfilUsuario().name())
                    .withExpiresAt(expiracaoToken())
                    .sign(algorithm);
            return new TokenDTO(token);
        } catch (IllegalArgumentException e){
            throw new TokenInvalidException("Token é invalido!!");
        }
    }

    public String validarToken(String token) throws TokenInvalidException{
        try {
            Algorithm algorithm = Algorithm.HMAC256(valueToken);
            String tokenValidar = JWT.require(algorithm)
                    .withIssuer("Home_Living")
                    .build()
                    .verify(token)
                    .getSubject();
            return tokenValidar;
        } catch (IllegalArgumentException e){
            throw new TokenInvalidException("Token invalido");
        }
    }

    public Instant expiracaoToken(){
        return ZonedDateTime.now(ZoneOffset.of("-03:00")).plusHours(1).toInstant();
    }
}
