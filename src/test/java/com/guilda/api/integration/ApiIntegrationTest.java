package com.guilda.api.integration;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.guilda.api.dto.request.AventureiroRequest;
import com.guilda.api.model.Classe;
import com.guilda.api.model.Organizacao;
import com.guilda.api.model.Usuario;
import com.guilda.api.repository.OrganizacaoRepository;
import com.guilda.api.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private OrganizacaoRepository organizacaoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    private Long organizacaoId;
    private Long usuarioId;

    @BeforeEach
    void setUp() {
        usuarioRepository.deleteAll();
        organizacaoRepository.deleteAll();

        Organizacao organizacao = new Organizacao();
        organizacao.setNome("Guilda Central");
        organizacao.setAtivo(true);
        organizacao = organizacaoRepository.save(organizacao);

        Usuario usuario = new Usuario();
        usuario.setNome("Operador da Guilda");
        usuario.setEmail("operador@guilda.test");
        usuario.setOrganizacao(organizacao);
        usuario = usuarioRepository.save(usuario);

        organizacaoId = organizacao.getId();
        usuarioId = usuario.getId();
    }

    @Test
    void deveRegistrarAventureiroQuandoAutenticado() throws Exception {
        AventureiroRequest request = new AventureiroRequest(
                "Luna",
                Classe.MAGO,
                12,
                organizacaoId,
                usuarioId
        );

        mockMvc.perform(post("/aventureiros")
                        .with(SecurityMockMvcRequestPostProcessors.httpBasic("operador", "operador123"))
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Luna"))
                .andExpect(jsonPath("$.classe").value("MAGO"))
                .andExpect(jsonPath("$.ativo").value(true));
    }

    @Test
    void devePermitirHealthCheckSemAutenticacao() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
}
