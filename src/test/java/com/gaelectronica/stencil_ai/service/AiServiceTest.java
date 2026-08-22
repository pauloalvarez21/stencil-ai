package com.gaelectronica.stencil_ai.service;

import com.gaelectronica.stencil_ai.config.OpenRouterProperties;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.web.client.RestClient;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * TEST UNITARIO de AiService
 *
 * ¿Qué es un test unitario?
 * → Prueba UNA sola clase de forma aislada.
 * → No necesita levantar Spring ni conectarse a la API real.
 * → Usa "mocks" (simulacros) para simular dependencias.
 *
 * ¿Qué es un mock?
 * → Un objeto falso que simula el comportamiento del real.
 * → Ejemplo: en vez de llamar a la API real, el mock devuelve
 *   una respuesta predefinida que tú controlas.
 */
class AiServiceTest {

    private AiService aiService;

    /**
     * @BeforeEach → Se ejecuta ANTES de cada test.
     * Aquí configuramos los mocks y creamos el servicio.
     */
    @BeforeEach
    void setUp() {
        // Creamos propiedades ficticias (no necesitan valores reales)
        OpenRouterProperties props = new OpenRouterProperties(
                "fake-api-key",           // apiKey
                "https://fake.api.com",   // baseUrl
                "fake-model"              // model
        );

        // Mock de RestClient (no hace llamadas reales)
        RestClient mockRestClient = mock(RestClient.class);

        // Creamos el servicio con el mock y las propiedades fake
        aiService = new AiService(mockRestClient, props);
    }

    @Test
    @DisplayName("El servicio debe crearse correctamente con el modelo configurado")
    void shouldCreateServiceWithModel() {
        // Verificar que el servicio no es nulo
        assertNotNull(aiService, "El servicio no debe ser nulo");
    }
}
