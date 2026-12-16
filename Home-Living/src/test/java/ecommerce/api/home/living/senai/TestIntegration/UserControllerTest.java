package ecommerce.api.home.living.senai.TestIntegration;

import ecommerce.api.home.living.senai.controller.UsuarioController;
import ecommerce.api.home.living.senai.service.UsuarioClientService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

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
    void deveCadastrarUserComSucesso() throws Exception {
    }
}
