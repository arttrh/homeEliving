package ecommerce.api.home.living.senai.repository;

import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioClientRepository extends JpaRepository<UsuarioCliente, Long> {
    Optional<UsuarioCliente> findByEmail(String email);
    boolean existsByEmail(String email);

}
