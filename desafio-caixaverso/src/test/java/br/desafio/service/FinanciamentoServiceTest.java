package br.desafio.service;

import br.desafio.dto.SimulacaoFinanciamentoRequest;
import br.desafio.entity.ParcelaFinanciamento;
import br.desafio.entity.SimulacaoFinanciamento;
import br.desafio.exception.EntradaInvalidaException;
import br.desafio.exception.ParametroInvalidoException;
import br.desafio.exception.SimulacaoNaoEncontradaException;
import br.desafio.repository.FinanciamentoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes unitários para FinanciamentoService")
class FinanciamentoServiceTest {

    @Mock
    FinanciamentoRepository repository;

    @InjectMocks
    FinanciamentoService service;

    private SimulacaoFinanciamentoRequest requestValido;

    @BeforeEach
    void setUp() {
        requestValido = new SimulacaoFinanciamentoRequest(
                new BigDecimal("10000"),
                new BigDecimal("1.5"),
                12
        );
    }

    // ========== VALIDAÇÃO DE ENTRADA ==========

    @Test
    @DisplayName("Deve lançar exceção quando prazo é nulo")
    void testValidarEntrada_PrazoNulo() {
        // Arrange
        var requestInvalido = new SimulacaoFinanciamentoRequest(
                new BigDecimal("10000"),
                new BigDecimal("1.5"),
                null
        );

        // Act & Assert
        assertThrows(EntradaInvalidaException.class,
                () -> service.criaSimulacao(requestInvalido),
                "Deve lançar exceção para prazo nulo"
        );
    }

    @Test
    @DisplayName("Deve lançar exceção quando prazo é zero ou negativo")
    void testValidarEntrada_PrazoInvalido() {
        // Arrange
        var requestInvalido = new SimulacaoFinanciamentoRequest(
                new BigDecimal("10000"),
                new BigDecimal("1.5"),
                0
        );

        // Act & Assert
        assertThrows(EntradaInvalidaException.class,
                () -> service.criaSimulacao(requestInvalido)
        );
    }

    @Test
    @DisplayName("Deve lançar exceção quando taxa de juros é nula")
    void testValidarEntrada_TaxaJurosNula() {
        // Arrange
        var requestInvalido = new SimulacaoFinanciamentoRequest(
                new BigDecimal("10000"),
                null,
                12
        );

        // Act & Assert
        assertThrows(EntradaInvalidaException.class,
                () -> service.criaSimulacao(requestInvalido)
        );
    }

    @Test
    @DisplayName("Deve lançar exceção quando taxa de juros é zero ou negativa")
    void testValidarEntrada_TaxaJurosInvalida() {
        // Arrange
        var requestInvalido = new SimulacaoFinanciamentoRequest(
                new BigDecimal("10000"),
                new BigDecimal("0"),
                12
        );

        // Act & Assert
        assertThrows(EntradaInvalidaException.class,
                () -> service.criaSimulacao(requestInvalido)
        );
    }

    @Test
    @DisplayName("Deve lançar exceção quando valor inicial é nulo")
    void testValidarEntrada_ValorInicialNulo() {
        // Arrange
        var requestInvalido = new SimulacaoFinanciamentoRequest(
                null,
                new BigDecimal("1.5"),
                12
        );

        // Act & Assert
        assertThrows(EntradaInvalidaException.class,
                () -> service.criaSimulacao(requestInvalido)
        );
    }

    @Test
    @DisplayName("Deve lançar exceção quando valor inicial é zero ou negativo")
    void testValidarEntrada_ValorInicialInvalido() {
        // Arrange
        var requestInvalido = new SimulacaoFinanciamentoRequest(
                new BigDecimal("-1000"),
                new BigDecimal("1.5"),
                12
        );

        // Act & Assert
        assertThrows(EntradaInvalidaException.class,
                () -> service.criaSimulacao(requestInvalido)
        );
    }

    // ========== CRIAÇÃO DE SIMULAÇÃO ==========

    @Test
    @DisplayName("Deve criar simulação com sucesso")
    void testCriaSimulacao_Sucesso() {
        // Arrange
        doNothing().when(repository).persist(any(SimulacaoFinanciamento.class));

        // Act
        var resultado = service.criaSimulacao(requestValido);

        // Assert
        assertNotNull(resultado);
        assertEquals(new BigDecimal("10000"), resultado.getValorInicial());
        assertEquals(new BigDecimal("1.5"), resultado.getTaxaJurosMensal());
        assertEquals(12, resultado.getPrazoTotal());
        assertNotNull(resultado.getParcelas());
        assertEquals(12, resultado.getParcelas().size());
        verify(repository, times(1)).persist(resultado);
    }

    @Test
    @DisplayName("Deve calcular juros totais corretamente")
    void testCriaSimulacao_CalculoJurosTotais() {
        // Arrange
        doNothing().when(repository).persist(any(SimulacaoFinanciamento.class));

        // Act
        var resultado = service.criaSimulacao(requestValido);

        // Assert
        assertNotNull(resultado.getValorJurosTotal());
        assertTrue(resultado.getValorJurosTotal().compareTo(BigDecimal.ZERO) > 0);
        assertEquals(2, resultado.getValorJurosTotal().scale());
    }

    @Test
    @DisplayName("Deve definir valor final total corretamente")
    void testCriaSimulacao_ValorFinalTotal() {
        // Arrange
        doNothing().when(repository).persist(any(SimulacaoFinanciamento.class));

        // Act
        var resultado = service.criaSimulacao(requestValido);

        // Assert
        assertNotNull(resultado.getValorFinalTotal());
        assertTrue(resultado.getValorFinalTotal().compareTo(resultado.getValorInicial()) >= 0);
        assertEquals(2, resultado.getValorFinalTotal().scale());
    }

    // ========== CÁLCULO DE PARCELAS ==========

    @Test
    @DisplayName("Deve calcular todas as parcelas corretamente")
    void testCalculoParcelas_QuantidadeEValores() {
        // Arrange
        doNothing().when(repository).persist(any(SimulacaoFinanciamento.class));

        // Act
        var resultado = service.criaSimulacao(requestValido);

        // Assert
        assertEquals(12, resultado.getParcelas().size());
        
        // Verificar primeira parcela
        ParcelaFinanciamento primeira = resultado.getParcelas().get(0);
        assertEquals(1, primeira.getMes());
        assertEquals(new BigDecimal("10000"), primeira.getSaldoInicial());

        // Verificar última parcela
        ParcelaFinanciamento ultima = resultado.getParcelas().get(11);
        assertEquals(12, ultima.getMes());
    }

    @Test
    @DisplayName("Deve calcular juros corretamente em cada parcela")
    void testCalculoJurosParcela() {
        // Arrange
        doNothing().when(repository).persist(any(SimulacaoFinanciamento.class));

        // Act
        var resultado = service.criaSimulacao(requestValido);

        // Assert
        ParcelaFinanciamento primeira = resultado.getParcelas().get(0);
        // Juros = 10000 * (1.5/100) = 150.00
        assertEquals(new BigDecimal("150.00"), primeira.getJuros());
        
        // Saldo final = 10000 + 150 = 10150
        assertEquals(new BigDecimal("10150.00"), primeira.getSaldoFinal());
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 6, 12, 24, 60})
    @DisplayName("Deve criar parcelas para diferentes prazos")
    void testCalculoParcelas_DiferentesPrazos(int prazo) {
        // Arrange
        var request = new SimulacaoFinanciamentoRequest(
                new BigDecimal("5000"),
                new BigDecimal("2.0"),
                prazo
        );
        doNothing().when(repository).persist(any(SimulacaoFinanciamento.class));

        // Act
        var resultado = service.criaSimulacao(request);

        // Assert
        assertEquals(prazo, resultado.getParcelas().size());
    }

    @Test
    @DisplayName("Deve calcular saldo inicial de cada parcela corretamente")
    void testCalculoSaldoInicial_Progressao() {
        // Arrange
        doNothing().when(repository).persist(any(SimulacaoFinanciamento.class));

        // Act
        var resultado = service.criaSimulacao(requestValido);

        // Assert
        List<ParcelaFinanciamento> parcelas = resultado.getParcelas();
        
        for (int i = 0; i < parcelas.size() - 1; i++) {
            // Saldo inicial da próxima deve ser saldo final da anterior
            assertEquals(
                    parcelas.get(i).getSaldoFinal(),
                    parcelas.get(i + 1).getSaldoInicial()
            );
        }
    }

    // ========== CONSULTA DE SIMULAÇÃO ==========

    @Test
    @DisplayName("Deve consultar simulação com sucesso")
    void testConsultaSimulacao_Sucesso() {
        // Arrange
        SimulacaoFinanciamento simulacao = new SimulacaoFinanciamento(
                new BigDecimal("10000"),
                new BigDecimal("1.5"),
                12
        );
        simulacao.setId(1L);
        
        when(repository.findById(1L)).thenReturn(simulacao);

        // Act
        var resultado = service.consultaSimulacao(1L);

        // Assert
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        verify(repository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Deve lançar exceção quando ID é nulo")
    void testConsultaSimulacao_IdNulo() {
        // Act & Assert
        assertThrows(ParametroInvalidoException.class,
                () -> service.consultaSimulacao(null)
        );
        
        verify(repository, never()).findById(any());
    }

    @Test
    @DisplayName("Deve lançar exceção quando simulação não é encontrada")
    void testConsultaSimulacao_NaoEncontrada() {
        // Arrange
        when(repository.findById(999L)).thenReturn(null);

        // Act & Assert
        assertThrows(SimulacaoNaoEncontradaException.class,
                () -> service.consultaSimulacao(999L)
        );
        
        verify(repository, times(1)).findById(999L);
    }

    // ========== CASOS EXTREMOS ==========

    @Test
    @DisplayName("Deve calcular corretamente com prazo de 1 mês")
    void testCriaSimulacao_PrazoUmMes() {
        // Arrange
        var request = new SimulacaoFinanciamentoRequest(
                new BigDecimal("1000"),
                new BigDecimal("1.0"),
                1
        );
        doNothing().when(repository).persist(any(SimulacaoFinanciamento.class));

        // Act
        var resultado = service.criaSimulacao(request);

        // Assert
        assertEquals(1, resultado.getParcelas().size());
        // Juros = 1000 * (1.0/100) = 10.00
        assertEquals(new BigDecimal("10.00"), resultado.getParcelas().get(0).getJuros());
    }

    @Test
    @DisplayName("Deve calcular com valores muito altos")
    void testCriaSimulacao_ValorAlto() {
        // Arrange
        var request = new SimulacaoFinanciamentoRequest(
                new BigDecimal("999999.99"),
                new BigDecimal("0.5"),
                24
        );
        doNothing().when(repository).persist(any(SimulacaoFinanciamento.class));

        // Act
        var resultado = service.criaSimulacao(request);

        // Assert
        assertEquals(24, resultado.getParcelas().size());
        assertNotNull(resultado.getValorFinalTotal());
    }

    @Test
    @DisplayName("Deve calcular com taxa de juros muito pequena")
    void testCriaSimulacao_TaxaBaixa() {
        // Arrange
        var request = new SimulacaoFinanciamentoRequest(
                new BigDecimal("10000"),
                new BigDecimal("0.01"),
                12
        );
        doNothing().when(repository).persist(any(SimulacaoFinanciamento.class));

        // Act
        var resultado = service.criaSimulacao(request);

        // Assert
        assertTrue(resultado.getValorJurosTotal().compareTo(BigDecimal.ZERO) > 0);
        assertEquals(2, resultado.getValorJurosTotal().scale());
    }

    @Test
    @DisplayName("Deve trabalhar com números decimais precisos")
    void testCriaSimulacao_PrecisaoBigDecimal() {
        // Arrange
        var request = new SimulacaoFinanciamentoRequest(
                new BigDecimal("12345.67"),
                new BigDecimal("2.34"),
                36
        );
        doNothing().when(repository).persist(any(SimulacaoFinanciamento.class));

        // Act
        var resultado = service.criaSimulacao(request);

        // Assert
        assertNotNull(resultado);
        assertEquals(36, resultado.getParcelas().size());
        // Verificar que todos os valores têm escala 2
        resultado.getParcelas().forEach(parcela -> {
            assertEquals(2, parcela.getJuros().scale());
            assertEquals(2, parcela.getSaldoInicial().scale());
            assertEquals(2, parcela.getSaldoFinal().scale());
        });
    }
}

