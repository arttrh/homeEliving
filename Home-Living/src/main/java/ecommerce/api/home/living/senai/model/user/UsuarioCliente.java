package ecommerce.api.home.living.senai.model.user;

import ecommerce.api.home.living.senai.dto.usuario.request.UserUpdateDTO;
import ecommerce.api.home.living.senai.handler.exception.EmailInvalid;
import ecommerce.api.home.living.senai.handler.exception.NameIsNull;
import ecommerce.api.home.living.senai.handler.exception.PasswordInvalid;
import ecommerce.api.home.living.senai.handler.exception.PasswordInvalidationMinRequirements;
import ecommerce.api.home.living.senai.model.Pedido;
import ecommerce.api.home.living.senai.model.enums.PerfilAcesso;
import jakarta.persistence.*;
import lombok.Getter;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "usuario_clients")
@Getter
public class UsuarioCliente implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nome", nullable = false, length = 150)
    private String nome;
    @Column(name = "email", nullable = false, length = 100, unique = true)
    private String email;
    @Column(name = "senha", nullable = false, length = 100)
    private String senha;
    private boolean ativo = true;
    @OneToMany(mappedBy = "idUsuario", fetch = FetchType.LAZY)
    private List<Pedido> pedidos;
    @Enumerated(EnumType.STRING)
    @Column(name = "perfil_acesso")
    private PerfilAcesso perfil;

    public UsuarioCliente(String nome, String email, String senhaHash, PerfilAcesso perfil) {
        this.nome = validarNome(nome);
        this.email = validarEmail(email);
        this.senha = validarSenhaHash(senhaHash);
        this.perfil = perfil;
    }

    public UsuarioCliente() {
    }

    public UsuarioCliente(Long id, String email, String nome, String senha, PerfilAcesso perfil) {
        this.id = id;
        this.nome = validarNome(nome);
        this.email = validarEmail(email);
        this.senha = validarSenhaHash(senha);
        this.perfil = perfil;
    }

    public void desativarUser(Long id) {
        if (!this.id.equals(id)){
            System.out.println("Usuario é diferente do banco de dados");
        }
        this.ativo = false;
    }

    public void ativarUsuario(Long id){
        if (!this.id.equals(id)){
            System.out.println("usuario é diferendo do banco de dados");
        }
        this.ativo = true;
    }

    private String validarNome(String nome){
        int MIN_LENGHT_NAME = 2;
        if (nome == null || nome.isBlank() || nome.length() < MIN_LENGHT_NAME){
            throw new NameIsNull("Nome é invalido por favor");
        }
        return nome;
    }

    private String validarEmail(String email){
    int MIN_LENGHT_EMAIL = 2;
        if (email.length() < MIN_LENGHT_EMAIL || email.isBlank() || !email.contains("@")){
            throw new EmailInvalid("Email invalido por favor verificar");
        }
        return email;
    }

    private String validarSenhaHash(String senha){
      byte MIN_PASSWORD = 72;
      Objects.requireNonNull(senha);
      if (senha.isBlank()){
          throw new PasswordInvalidationMinRequirements("a senha não pode ser nula");
      }
      if (senha.length() > MIN_PASSWORD || senha.length() < 2 ){
          throw new PasswordInvalid("Senha requer um valor valido");
      }
      return senha;
    }

    public void atualizarUser(UserUpdateDTO dto){
        Objects.requireNonNull(dto);
        if (!(dto.name() == null || !dto.name().isBlank())){
            this.nome = dto.name();
        }
        if (!(dto.email() == null || !dto.email().isBlank())){
            this.email = dto.email();
        }
        if (!(dto.password() == null || !dto.password().isBlank())){
            this.senha = dto.password();
        }
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UsuarioCliente user)) return false;
        return id != null && id.equals(user.getId());
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (this.perfil == null){
            return List.of();
        }
        return List.of(new SimpleGrantedAuthority("ROLE_" + perfil.name()));
    }

    @Override
    public @Nullable String getPassword() {
        if (senha == null){
            throw new IllegalArgumentException("senha invalida");
        }
        return getSenha();
    }

    @Override
    public String getUsername() {
        return getEmail();
    }
}
