package ecommerce.api.home.living.senai.service;

import ecommerce.api.home.living.senai.dto.pedido.response.PedidoDetailsDTO;
import ecommerce.api.home.living.senai.model.ecommerce.pedido.Pedido;
import ecommerce.api.home.living.senai.model.user.UsuarioCliente;
import ecommerce.api.home.living.senai.repository.PedidoRepository;
import ecommerce.api.home.living.senai.repository.UsuarioClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PedidoService {
    private final UsuarioClientRepository repository;
    private final PedidoRepository pedidoRepository;

    public PedidoDetailsDTO create(Long idUser, PedidoCreateDTO pedidoCreateDTO){
        if (idUser == null){
            throw new IllegalArgumentException("Usuario nulo");
        }
        UsuarioCliente userDB = repository.findById(idUser)
                 .orElseThrow(() -> new UsernameNotFoundException("Usuario não encontrado"));
        Pedido create = new Pedido();
        pedidoRepository.save(create);
        return null;
    }
}
