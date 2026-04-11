package com.guilda.api.controller;

import com.guilda.api.dto.AventureiroResumoDTO;
import com.guilda.api.service.AventureiroService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AventureiroController.class)
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
class AventureiroControllerWebMvcTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AventureiroService aventureiroService;

    @Test
    void deveListarResumoPaginadoDeAventureiros() throws Exception {
        PageImpl<AventureiroResumoDTO> pagina = new PageImpl<>(
                List.of(new AventureiroResumoDTO(1L, "Aria", "ARQUEIRO", 9, true)),
                PageRequest.of(0, 10),
                1
        );

        Mockito.when(aventureiroService.listar(null, null, null, 1, 0, 10)).thenReturn(pagina);

        mockMvc.perform(get("/aventureiros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].nome").value("Aria"))
                .andExpect(jsonPath("$.content[0].classe").value("ARQUEIRO"))
                .andExpect(jsonPath("$.content[0].nivel").value(9));
    }
}
