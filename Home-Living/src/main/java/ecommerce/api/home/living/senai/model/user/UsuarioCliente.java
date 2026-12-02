package ecommerce.api.home.living.senai.model.user;

import ecommerce.api.home.living.senai.handler.exception.EmailInvalid;
import ecommerce.api.home.living.senai.handler.exception.NameIsNull;
import ecommerce.api.home.living.senai.handler.exception.PasswordInvalid;
import ecommerce.api.home.living.senai.handler.exception.PasswordInvalidationMinRequirements;
import ecommerce.api.home.living.senai.model.Pedido;
import ecommerce.api.home.living.senai.model.enums.PerfilAcesso;
import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;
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
    @NotAudited
    private String senha;
    private boolean ativo = true;

    @OneToMany(mappedBy = "idUsuario", fetch = FetchType.LAZY)
    @NotAudited
    private List<Pedido> pedidos;
    @Enumerated(EnumType.STRING)
    @Column(name = "perfil_usuario")
    private PerfilAcesso perfilUsuario;

    public UsuarioCliente(String nome, String email, String senhaHash) {
        this.nome = validarNome(nome);
        this.email = validarEmail(email);
        this.senha = validarSenhaHash(senhaHash);
    }

    public UsuarioCliente() {
    }

    public void desativarUser() {
        this.ativo = false;
    }

    public void ativarUsuario(){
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
          throw new PasswordInvalidationMinRequirements("O minimo é requerido");
      }
      if (senha.length() < MIN_PASSWORD || senha.length() > MIN_PASSWORD){
          throw new PasswordInvalid("Senha requer um valor valido");
      }
      return senha;
    }

    public void atualizarUser(UsuarioCliente dto){
        Objects.requireNonNull(dto);
        if (!(getNome() == null || !dto.getEmail().isBlank())){
            this.nome = dto.getNome();
        }
        if (!(dto.getEmail() == null || !dto.getEmail().isBlank())){
            this.email = dto.getEmail();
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

    public boolean getUsuarioAtivo(){
        return this.ativo;
    }

    public boolean getUsuarioInativo(){
        return this.ativo = false;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (this.perfilUsuario == null){
            return List.of();
        }
        return List.of(new SimpleGrantedAuthority("ROLE_" + perfilUsuario.getPegarPerfilAcesso()));
    }

    @Override
    public @Nullable String getPassword() {
        return getSenha();
    }

    @Override
    public String getUsername() {
        return getEmail();
    }
}
