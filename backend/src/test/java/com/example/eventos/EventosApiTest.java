package com.example.eventos;

import com.example.eventos.repository.EventoRepository;
import com.example.eventos.repository.ParticipanteRepository;
import com.example.eventos.repository.UsuarioRepository;
import com.jayway.jsonpath.JsonPath;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockHttpServletRequestBuilder;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class EventosApiTest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private EventoRepository eventoRepository;
    @Autowired
    private ParticipanteRepository participanteRepository;

    private String token;

    @BeforeEach
    void preparar() throws Exception {
        eventoRepository.deleteAll();
        usuarioRepository.deleteAll();
        token = registrar("ana@teste.com");
    }

    @Test
    void loginFuncionaESenhaFicaComHash() throws Exception {
        enviar(post("/auth/login"), null, "{\"email\":\"ANA@teste.com\",\"senha\":\"senha123\"}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty());
        enviar(post("/auth/login"), null, "{\"email\":\"ana@teste.com\",\"senha\":\"errada\"}")
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.mensagem").value("E-mail ou senha incorretos"));
        assertNotEquals("senha123", usuarioRepository.findByEmail("ana@teste.com").orElseThrow().getSenha());
    }

    @Test
    void naoRegistraEmailRepetido() throws Exception {
        enviar(post("/auth/register"), null, registro("ana@teste.com")).andExpect(status().isConflict());
    }

    @Test
    void rotasProtegidasExigemToken() throws Exception {
        mockMvc.perform(get("/eventos")).andExpect(status().isUnauthorized());
        mockMvc.perform(get("/eventos").header("Authorization", "Bearer token.falso.aqui"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    void crudDeEvento() throws Exception {
        int id = criarEvento(10);

        enviar(get("/eventos"), token, null).andExpect(jsonPath("$.length()").value(1));
        enviar(put("/eventos/" + id), token, evento("Novo título", 20))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Novo título"))
                .andExpect(jsonPath("$.souOrganizador").value(true));
        enviar(delete("/eventos/" + id), token, null).andExpect(status().isNoContent());
        enviar(get("/eventos/" + id), token, null).andExpect(status().isNotFound());
    }

    @Test
    void validaDadosDoEvento() throws Exception {
        enviar(post("/eventos"), token, evento("", 0)).andExpect(status().isBadRequest());
        enviar(post("/eventos"), token, "{invalido").andExpect(status().isBadRequest());
    }

    @Test
    void somenteOrganizadorGerenciaOEvento() throws Exception {
        int id = criarEvento(10);
        String outro = registrar("bia@teste.com");

        enviar(get("/eventos/" + id), outro, null)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.souOrganizador").value(false));
        enviar(put("/eventos/" + id), outro, evento("X", 5)).andExpect(status().isForbidden());
        enviar(delete("/eventos/" + id), outro, null).andExpect(status().isForbidden());
        enviar(get("/eventos/" + id + "/participantes"), outro, null).andExpect(status().isForbidden());
    }

    @Test
    void controlaParticipantesEVagas() throws Exception {
        int id = criarEvento(2);
        String rota = "/eventos/" + id + "/participantes";

        String corpo = enviar(post(rota), token, participante("a@teste.com"))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        enviar(post(rota), token, participante("a@teste.com")).andExpect(status().isConflict());
        enviar(post(rota), token, participante("b@teste.com")).andExpect(status().isCreated());
        enviar(post(rota), token, participante("c@teste.com"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.mensagem").value("O evento está lotado"));
        enviar(put("/eventos/" + id), token, evento("Evento", 1)).andExpect(status().isConflict());

        int participanteId = JsonPath.read(corpo, "$.id");
        enviar(delete(rota + "/" + participanteId), token, null).andExpect(status().isNoContent());
        enviar(get(rota), token, null).andExpect(jsonPath("$.length()").value(1));

        // Excluir o evento também exclui os participantes
        enviar(delete("/eventos/" + id), token, null).andExpect(status().isNoContent());
        assertEquals(0, participanteRepository.count());
    }

    @Test
    void swaggerEPublico() throws Exception {
        mockMvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("Gerenciador de Eventos API"));
        mockMvc.perform(get("/swagger-ui/index.html")).andExpect(status().isOk());
    }

    private String registrar(String email) throws Exception {
        String corpo = enviar(post("/auth/register"), null, registro(email))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        return JsonPath.read(corpo, "$.token");
    }

    private int criarEvento(int capacidade) throws Exception {
        String corpo = enviar(post("/eventos"), token, evento("Evento", capacidade))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        return JsonPath.read(corpo, "$.id");
    }

    private ResultActions enviar(MockHttpServletRequestBuilder req, String jwt, String json) throws Exception {
        if (jwt != null) {
            req.header("Authorization", "Bearer " + jwt);
        }
        if (json != null) {
            req.contentType(MediaType.APPLICATION_JSON).content(json);
        }
        return mockMvc.perform(req);
    }

    private String registro(String email) {
        return "{\"nome\":\"Teste\",\"email\":\"%s\",\"senha\":\"senha123\"}".formatted(email);
    }

    private String evento(String titulo, int capacidade) {
        return """
                {"titulo":"%s","descricao":"Teste","local":"Sala 1",
                 "dataHora":"2027-03-15T19:00","capacidade":%d}
                """.formatted(titulo, capacidade);
    }

    private String participante(String email) {
        return "{\"nome\":\"Pessoa\",\"email\":\"%s\"}".formatted(email);
    }
}
