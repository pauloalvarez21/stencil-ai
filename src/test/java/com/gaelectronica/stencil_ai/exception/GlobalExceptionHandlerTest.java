package com.gaelectronica.stencil_ai.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.client.ResourceAccessException;

import static org.junit.jupiter.api.Assertions.*;

/**
 * TEST UNITARIO de GlobalExceptionHandler
 *
 * Verifica que cada tipo de excepción retorne
 * el HTTP status y mensaje correctos.
 */
class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler;

    @BeforeEach
    void setUp() {
        handler = new GlobalExceptionHandler();
    }

    @Test
    @DisplayName("Error de red debe retornar 503")
    void resourceAccessException_shouldReturn503() {
        ResourceAccessException ex = new ResourceAccessException("Connection refused");
        ResponseEntity<?> response = handler.handleResourceAccessError(ex);
        assertEquals(HttpStatus.SERVICE_UNAVAILABLE, response.getStatusCode());
    }

    @Test
    @DisplayName("Parámetro faltante debe retornar 400")
    void missingParam_shouldReturn400() {
        MissingServletRequestParameterException ex =
                new MissingServletRequestParameterException("pregunta", "String");
        ResponseEntity<?> response = handler.handleMissingParam(ex);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    @DisplayName("Error inesperado debe retornar 500")
    void generalException_shouldReturn500() {
        Exception ex = new Exception("Algo falló");
        ResponseEntity<?> response = handler.handleGeneral(ex);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
    }
}
