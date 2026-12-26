package com.lggustavodev.premiodaresenha;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class HealthEndpointTests {

    private final MockMvc mockMvc;

    @Autowired
    HealthEndpointTests(MockMvc mockMvc) {
        this.mockMvc = mockMvc;
    }

    @Test
    void deveRetornarAplicacaoSaudavel() throws Exception {
        // Arrange
        var requisicao = get("/actuator/health");

        // Act
        var resultado = mockMvc.perform(requisicao);

        // Assert
        resultado.andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"));
    }
}