package ecommerce.api.home.living.senai.repository.crud;

import ecommerce.api.home.living.senai.dto.usuario.request.UserCreateDTO;
import ecommerce.api.home.living.senai.dto.usuario.request.UserUpdateDTO;
import ecommerce.api.home.living.senai.dto.usuario.response.UserDetailsDTO;
import ecommerce.api.home.living.senai.dto.usuario.response.UserListDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

public interface UserCrudInterface <C, R, U, D>{
    ResponseEntity<UserDetailsDTO> created(UserCreateDTO dto, UriComponentsBuilder uri);
    ResponseEntity <List<UserListDTO>> findAll();
    ResponseEntity<UserDetailsDTO> findByUser(Long id);
    ResponseEntity<@Valid  UserUpdateDTO> updateUser(UserUpdateDTO dto);
    ResponseEntity <Void> delete(Long id);
    ResponseEntity <Void> ativarUser(Long id);
}
