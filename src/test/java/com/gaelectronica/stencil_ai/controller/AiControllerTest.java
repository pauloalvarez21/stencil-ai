package com.gaelectronica.stencil_ai.controller;

import com.gaelectronica.stencil_ai.dto.AiResponse;
import com.gaelectronica.stencil_ai.service.AiService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * TEST UNITARIO de AiController
 *
 * ¿Qué es MockMvc?
 * → Simula peticiones HTTP sin levantar un servidor real.
 * → Puedes hacer GET, POST y verificar respuestas.
 *
 * Ejemplo: en vez de abrir el navegador y escribir
 * localhost:8080/api/preguntar, MockMvc hace eso internamente
 * y tú verificas el resultado.
 */
class AiControllerTest {

    private MockMvc mockMvc;
    private AiService mockAiService;

    @BeforeEach
    void setUp() {
        // Mock del servicio (no llama a la API real)
        mockAiService = mock(AiService.class);

        // Controller con el mock
        AiController controller = new AiController(mockAiService);

        // MockMvc simula peticiones HTTP
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    // ═══════════════════════════════════════════════════════
    // TESTS DEL ENDPOINT GET /api/preguntar
    // ═══════════════════════════════════════════════════════

    @Test
    @DisplayName("GET /api/preguntar con parámetro debe retornar 200")
    void getPreguntar_withParam_shouldReturn200() throws Exception {
        // Arrange: Configurar el mock
        AiResponse fakeResponse = new AiResponse(
                "chatcmpl-123", "fake-model", List.of(), null
        );
        when(mockAiService.preguntar(anyString())).thenReturn(fakeResponse);

        // Act & Assert: Hacer GET y verificar
        mockMvc.perform(get("/api/preguntar").param("pregunta", "hola"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("chatcmpl-123"))
                .andExpect(jsonPath("$.model").value("fake-model"));
    }

    @Test
    @DisplayName("GET /api/preguntar sin parámetro debe retornar 400")
    void getPreguntar_withoutParam_shouldReturn400() throws Exception {
        mockMvc.perform(get("/api/preguntar"))
                .andExpect(status().isBadRequest());
    }

    // ═══════════════════════════════════════════════════════
    // TESTS DEL ENDPOINT POST /api/preguntar
    // ═══════════════════════════════════════════════════════

    @Test
    @DisplayName("POST /api/preguntar con JSON válido debe retornar 200")
    void postPreguntar_withValidJson_shouldReturn200() throws Exception {
        // Arrange
        AiResponse fakeResponse = new AiResponse(
                "chatcmpl-456", "fake-model", List.of(), null
        );
        when(mockAiService.preguntar(anyString())).thenReturn(fakeResponse);

        // Act & Assert
        mockMvc.perform(post("/api/preguntar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"pregunta\": \"hola\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("chatcmpl-456"));
    }

    @Test
    @DisplayName("POST /api/preguntar sin content-type debe retornar 415")
    void postPreguntar_withoutContentType_shouldReturn415() throws Exception {
        mockMvc.perform(post("/api/preguntar")
                        .content("pregunta=hola"))
                .andExpect(status().isUnsupportedMediaType());
    }
}
