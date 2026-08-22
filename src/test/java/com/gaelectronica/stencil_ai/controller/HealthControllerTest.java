package com.gaelectronica.stencil_ai.controller;

import com.gaelectronica.stencil_ai.config.OpenRouterProperties;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * TEST UNITARIO de HealthController
 *
 * Verifica que el endpoint de salud funcione correctamente
 * y devuelva la información esperada.
 */
class HealthControllerTest {

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        OpenRouterProperties props = new OpenRouterProperties(
                "test-key", "https://test.api.com", "test-model"
        );
        HealthController controller = new HealthController(props);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    @DisplayName("GET /api/health debe retornar status UP")
    void health_shouldReturnStatusUp() throws Exception {
        mockMvc.perform(get("/api/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.service").value("stencil-ai"))
                .andExpect(jsonPath("$.model").value("test-model"))
                .andExpect(jsonPath("$.timestamp").exists());
    }
}
