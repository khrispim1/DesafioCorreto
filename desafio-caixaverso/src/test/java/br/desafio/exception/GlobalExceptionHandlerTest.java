package br.desafio.exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import jakarta.ws.rs.core.Response;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes unitários para GlobalExceptionHandler")
class GlobalExceptionHandlerTest {

    private GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    @DisplayName("Deve tratar ParametroInvalidoException retornando 400")
    void testToResponse_ParametroInvalidoException() {
        // Arrange
        ParametroInvalidoException exception = new ParametroInvalidoException("ID não informado");

        // Act
        Response response = handler.toResponse(exception);

        // Assert
        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());
        assertNotNull(response.getEntity());
    }

    @Test
    @DisplayName("Deve tratar EntradaInvalidaException retornando 400")
    void testToResponse_EntradaInvalidaException() {
        // Arrange
        EntradaInvalidaException exception = new EntradaInvalidaException("Valor inválido");

        // Act
        Response response = handler.toResponse(exception);

        // Assert
        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());
        assertNotNull(response.getEntity());
    }

    @Test
    @DisplayName("Deve tratar SimulacaoNaoEncontradaException retornando 404")
    void testToResponse_SimulacaoNaoEncontradaException() {
        // Arrange
        SimulacaoNaoEncontradaException exception = new SimulacaoNaoEncontradaException("Simulação não encontrada");

        // Act
        Response response = handler.toResponse(exception);

        // Assert
        assertEquals(Response.Status.NOT_FOUND.getStatusCode(), response.getStatus());
        assertNotNull(response.getEntity());
    }

    @Test
    @DisplayName("Deve tratar exceção genérica retornando 500")
    void testToResponse_ExcecaoGenerica() {
        // Arrange
        Exception exception = new Exception("Erro inesperado");

        // Act
        Response response = handler.toResponse(exception);

        // Assert
        assertEquals(Response.Status.INTERNAL_SERVER_ERROR.getStatusCode(), response.getStatus());
        assertNotNull(response.getEntity());
    }

    @Test
    @DisplayName("Deve incluir informações na resposta de erro")
    void testToResponse_ContemInformacoes() {
        // Arrange
        ParametroInvalidoException exception = new ParametroInvalidoException("Teste de mensagem");

        // Act
        Response response = handler.toResponse(exception);

        // Assert
        assertEquals(Response.Status.BAD_REQUEST.getStatusCode(), response.getStatus());
        assertNotNull(response.getEntity());
        // Validar que tem as informações esperadas
        assertTrue(response.getEntity() instanceof java.util.Map);
    }
}

