package br.desafio.resource;

import br.desafio.dto.SimulacaoFinanciamentoRequest;
import br.desafio.dto.SimulacaoFinanciamentoResponse;
import br.desafio.entity.ParcelaFinanciamento;
import br.desafio.entity.SimulacaoFinanciamento;
import br.desafio.mapper.SimulacaoFinanciamentoMapper;
import br.desafio.service.FinanciamentoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes unitários para FinanciamentoResource")
class FinanciamentoResourceTest {

    @Mock
    FinanciamentoService service;

    @Mock
    SimulacaoFinanciamentoMapper mapper;

    @InjectMocks
    FinanciamentoResource resource;

    private SimulacaoFinanciamentoRequest requestValido;
    private SimulacaoFinanciamento simulacaoEntity;
    private SimulacaoFinanciamentoResponse simulacaoResponse;

    @BeforeEach
    void setUp() {
        requestValido = new SimulacaoFinanciamentoRequest(
                new BigDecimal("10000"),
                new BigDecimal("1.5"),
                12
        );

        simulacaoEntity = new SimulacaoFinanciamento(
                new BigDecimal("10000"),
                new BigDecimal("1.5"),
                12
        );
        simulacaoEntity.setId(1L);
        simulacaoEntity.setValorFinalTotal(new BigDecimal("11956.18"));
        simulacaoEntity.setValorJurosTotal(new BigDecimal("1956.18"));

        List<ParcelaFinanciamento> parcelas = new ArrayList<>();
        ParcelaFinanciamento parcela = new ParcelaFinanciamento(
                1,
                new BigDecimal("10000.00"),
                new BigDecimal("150.00"),
                new BigDecimal("10150.00")
        );
        parcela.setSimulacao(simulacaoEntity);
        parcelas.add(parcela);
        simulacaoEntity.setParcelas(parcelas);

        simulacaoResponse = new SimulacaoFinanciamentoResponse(
                1L,
                new BigDecimal("11956.18"),
                new BigDecimal("1956.18"),
                new ArrayList<>()
        );
    }

    // ========== POST - CRIAR SIMULAÇÃO ==========

    @Test
    @DisplayName("Deve criar simulação retornando 201 CREATED")
    void testCriaSimulacao_RetornaStatus201() {
        // Arrange
        when(service.criaSimulacao(requestValido)).thenReturn(simulacaoEntity);
        when(mapper.toDtoResponse(simulacaoEntity)).thenReturn(simulacaoResponse);

        // Act
        var response = resource.criaSimulacao(requestValido);

        // Assert
        assertEquals(201, response.getStatus());
        verify(service, times(1)).criaSimulacao(requestValido);
        verify(mapper, times(1)).toDtoResponse(simulacaoEntity);
    }

    @Test
    @DisplayName("Deve retornar entity mapeada para DTO")
    void testCriaSimulacao_RetornaDTO() {
        // Arrange
        when(service.criaSimulacao(requestValido)).thenReturn(simulacaoEntity);
        when(mapper.toDtoResponse(simulacaoEntity)).thenReturn(simulacaoResponse);

        // Act
        var response = resource.criaSimulacao(requestValido);
        var entity = response.getEntity();

        // Assert
        assertNotNull(entity);
        assertTrue(entity instanceof SimulacaoFinanciamentoResponse);
        assertEquals(1L, ((SimulacaoFinanciamentoResponse) entity).id());
    }

    @Test
    @DisplayName("Deve chamar service e mapper na sequência correta")
    void testCriaSimulacao_SequenciaCorreta() {
        // Arrange
        when(service.criaSimulacao(requestValido)).thenReturn(simulacaoEntity);
        when(mapper.toDtoResponse(simulacaoEntity)).thenReturn(simulacaoResponse);

        // Act
        resource.criaSimulacao(requestValido);

        // Assert
        InOrder inOrder = org.mockito.Mockito.inOrder(service, mapper);
        inOrder.verify(service).criaSimulacao(requestValido);
        inOrder.verify(mapper).toDtoResponse(simulacaoEntity);
    }

    @Test
    @DisplayName("Deve repassar exceção do service")
    void testCriaSimulacao_ExcecaoService() {
        // Arrange
        when(service.criaSimulacao(any())).thenThrow(new RuntimeException("Erro no service"));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> resource.criaSimulacao(requestValido));
        verify(mapper, never()).toDtoResponse(any());
    }

    // ========== GET - CONSULTAR SIMULAÇÃO ==========

    @Test
    @DisplayName("Deve consultar simulação retornando 200 OK")
    void testConsultaSimulacao_RetornaStatus200() {
        // Arrange
        when(service.consultaSimulacao(1L)).thenReturn(simulacaoEntity);
        when(mapper.toDtoResponse(simulacaoEntity)).thenReturn(simulacaoResponse);

        // Act
        var response = resource.consultaSimulacao(1L);

        // Assert
        assertEquals(200, response.getStatus());
        verify(service, times(1)).consultaSimulacao(1L);
        verify(mapper, times(1)).toDtoResponse(simulacaoEntity);
    }

    @Test
    @DisplayName("Deve retornar entity correta na consulta")
    void testConsultaSimulacao_RetornaDTO() {
        // Arrange
        when(service.consultaSimulacao(1L)).thenReturn(simulacaoEntity);
        when(mapper.toDtoResponse(simulacaoEntity)).thenReturn(simulacaoResponse);

        // Act
        var response = resource.consultaSimulacao(1L);
        var entity = response.getEntity();

        // Assert
        assertNotNull(entity);
        assertTrue(entity instanceof SimulacaoFinanciamentoResponse);
        assertEquals(1L, ((SimulacaoFinanciamentoResponse) entity).id());
    }

    @Test
    @DisplayName("Deve repassar exceção do service na consulta")
    void testConsultaSimulacao_ExcecaoService() {
        // Arrange
        when(service.consultaSimulacao(999L)).thenThrow(new RuntimeException("Simulação não encontrada"));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> resource.consultaSimulacao(999L));
        verify(mapper, never()).toDtoResponse(any());
    }

    @Test
    @DisplayName("Deve consultar com ID diferente")
    void testConsultaSimulacao_IDDiferente() {
        // Arrange
        Long idDiferente = 42L;
        when(service.consultaSimulacao(idDiferente)).thenReturn(simulacaoEntity);
        when(mapper.toDtoResponse(simulacaoEntity)).thenReturn(simulacaoResponse);

        // Act
        var response = resource.consultaSimulacao(idDiferente);

        // Assert
        assertEquals(200, response.getStatus());
        verify(service, times(1)).consultaSimulacao(idDiferente);
    }

    // ========== TESTES DE ESTADO DA RESPOSTA ==========

    @Test
    @DisplayName("Deve retornar Response com entity não nulo")
    void testCriaSimulacao_ResponseNaoNula() {
        // Arrange
        when(service.criaSimulacao(requestValido)).thenReturn(simulacaoEntity);
        when(mapper.toDtoResponse(simulacaoEntity)).thenReturn(simulacaoResponse);

        // Act
        var response = resource.criaSimulacao(requestValido);

        // Assert
        assertNotNull(response);
        assertNotNull(response.getEntity());
    }

    @Test
    @DisplayName("Deve criar múltiplas simulações independentemente")
    void testCriaSimulacao_Multiplas() {
        // Arrange
        SimulacaoFinanciamentoRequest request1 = new SimulacaoFinanciamentoRequest(
                new BigDecimal("5000"),
                new BigDecimal("1.0"),
                6
        );

        SimulacaoFinanciamento entity1 = new SimulacaoFinanciamento(
                new BigDecimal("5000"),
                new BigDecimal("1.0"),
                6
        );
        entity1.setId(1L);
        entity1.setParcelas(new ArrayList<>());

        SimulacaoFinanciamentoRequest request2 = new SimulacaoFinanciamentoRequest(
                new BigDecimal("15000"),
                new BigDecimal("2.0"),
                24
        );

        SimulacaoFinanciamento entity2 = new SimulacaoFinanciamento(
                new BigDecimal("15000"),
                new BigDecimal("2.0"),
                24
        );
        entity2.setId(2L);
        entity2.setParcelas(new ArrayList<>());

        SimulacaoFinanciamentoResponse response1 = new SimulacaoFinanciamentoResponse(
                1L,
                new BigDecimal("5000"),
                new BigDecimal("0"),
                new ArrayList<>()
        );

        SimulacaoFinanciamentoResponse response2 = new SimulacaoFinanciamentoResponse(
                2L,
                new BigDecimal("15000"),
                new BigDecimal("0"),
                new ArrayList<>()
        );

        when(service.criaSimulacao(request1)).thenReturn(entity1);
        when(mapper.toDtoResponse(entity1)).thenReturn(response1);
        when(service.criaSimulacao(request2)).thenReturn(entity2);
        when(mapper.toDtoResponse(entity2)).thenReturn(response2);

        // Act
        var resp1 = resource.criaSimulacao(request1);
        var resp2 = resource.criaSimulacao(request2);

        // Assert
        assertEquals(201, resp1.getStatus());
        assertEquals(201, resp2.getStatus());
        assertEquals(1L, ((SimulacaoFinanciamentoResponse) resp1.getEntity()).id());
        assertEquals(2L, ((SimulacaoFinanciamentoResponse) resp2.getEntity()).id());
    }

    @Test
    @DisplayName("Deve validar que Resource injeta Dependencies corretamente")
    void testResource_DependenciesInjetadas() {
        // Assert
        assertNotNull(resource);
        assertNotNull(resource.service);
        assertNotNull(resource.mapper);
    }
}

