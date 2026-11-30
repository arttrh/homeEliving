package ecommerce.api.home.living.senai.TestIntegration;

import ecommerce.api.home.living.senai.controller.UsuarioController;
import ecommerce.api.home.living.senai.dto.usuario.request.UserCreateDTO;
import ecommerce.api.home.living.senai.dto.usuario.response.UserDetailsDTO;
import ecommerce.api.home.living.senai.service.UsuarioClientService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.jsonPath;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UsuarioController.class)
public class UserControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper mapper;

    @MockitoBean
    private UsuarioClientService service;

    @Test
    @DisplayName("Deve retornar status 201 Created e o cabeçalho Location ao cadastrar usuário")
    void deveCadastrarUserComSucesso() throws Exception{
        UserCreateDTO dto = new UserCreateDTO("arthur", "dusadn@gmail.com", "1234567");
        UserDetailsDTO dtoSaida = new UserDetailsDTO(10L, "arthur", "dusadn@gmail.com");

        when(service.cadastrar(any(UserCreateDTO.class))).thenReturn(dtoSaida);
        mockMvc.perform(post("/user/cadastrar")
                .contentType(MediaType.APPLICATION_JSON)
                .content(mapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "http://localhost/user/10"));
    }
}
