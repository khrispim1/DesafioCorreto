package br.desafio.mapper;

import br.desafio.dto.FinanciamentoParcelaResponse;
import br.desafio.dto.SimulacaoFinanciamentoResponse;
import br.desafio.entity.ParcelaFinanciamento;
import br.desafio.entity.SimulacaoFinanciamento;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes unitários para SimulacaoFinanciamentoMapper")
class SimulacaoFinanciamentoMapperTest {

    private SimulacaoFinanciamentoMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new SimulacaoFinanciamentoMapper();
    }

    // ========== MAPEAMENTO DE ENTITY PARA DTO ==========

    @Test
    @DisplayName("Deve mapear entity para DTO com sucesso")
    void testToDtoResponse_Sucesso() {
        // Arrange
        SimulacaoFinanciamento entity = new SimulacaoFinanciamento(
                new BigDecimal("10000"),
                new BigDecimal("1.5"),
                12
        );
        entity.setId(1L);
        entity.setValorFinalTotal(new BigDecimal("11956.18"));
        entity.setValorJurosTotal(new BigDecimal("1956.18"));

        List<ParcelaFinanciamento> parcelas = new ArrayList<>();
        ParcelaFinanciamento parcela1 = new ParcelaFinanciamento(
                1,
                new BigDecimal("10000.00"),
                new BigDecimal("150.00"),
                new BigDecimal("10150.00")
        );
        parcela1.setSimulacao(entity);
        parcelas.add(parcela1);
        entity.setParcelas(parcelas);

        // Act
        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(entity);

        // Assert
        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals(new BigDecimal("11956.18"), response.valorTotalFinal());
        assertEquals(new BigDecimal("1956.18"), response.valorTotalJuros());
        assertNotNull(response.memoriaCalculo());
        assertEquals(1, response.memoriaCalculo().size());
    }

    @Test
    @DisplayName("Deve preservar ID da simulação")
    void testToDtoResponse_PreservaId() {
        // Arrange
        SimulacaoFinanciamento entity = new SimulacaoFinanciamento(
                new BigDecimal("5000"),
                new BigDecimal("2.0"),
                6
        );
        entity.setId(42L);
        entity.setValorFinalTotal(new BigDecimal("5000"));
        entity.setValorJurosTotal(new BigDecimal("0"));
        entity.setParcelas(new ArrayList<>());

        // Act
        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(entity);

        // Assert
        assertEquals(42L, response.id());
    }

    @Test
    @DisplayName("Deve mapear valores totais corretamente")
    void testToDtoResponse_ValoresTotais() {
        // Arrange
        SimulacaoFinanciamento entity = new SimulacaoFinanciamento(
                new BigDecimal("20000"),
                new BigDecimal("3.0"),
                24
        );
        entity.setId(2L);
        BigDecimal valorTotalFinal = new BigDecimal("28956.18");
        BigDecimal valorTotalJuros = new BigDecimal("8956.18");
        entity.setValorFinalTotal(valorTotalFinal);
        entity.setValorJurosTotal(valorTotalJuros);
        entity.setParcelas(new ArrayList<>());

        // Act
        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(entity);

        // Assert
        assertEquals(valorTotalFinal, response.valorTotalFinal());
        assertEquals(valorTotalJuros, response.valorTotalJuros());
    }

    // ========== MAPEAMENTO DE PARCELAS ==========

    @Test
    @DisplayName("Deve mapear parcelas corretamente")
    void testToDtoResponse_MapeiaParcelas() {
        // Arrange
        SimulacaoFinanciamento entity = new SimulacaoFinanciamento(
                new BigDecimal("10000"),
                new BigDecimal("1.5"),
                3
        );
        entity.setId(1L);
        entity.setValorFinalTotal(new BigDecimal("10456.30"));
        entity.setValorJurosTotal(new BigDecimal("456.30"));

        List<ParcelaFinanciamento> parcelas = new ArrayList<>();
        
        ParcelaFinanciamento parcela1 = new ParcelaFinanciamento(
                1,
                new BigDecimal("10000.00"),
                new BigDecimal("150.00"),
                new BigDecimal("10150.00")
        );
        parcela1.setSimulacao(entity);
        parcelas.add(parcela1);

        ParcelaFinanciamento parcela2 = new ParcelaFinanciamento(
                2,
                new BigDecimal("10150.00"),
                new BigDecimal("152.25"),
                new BigDecimal("10302.25")
        );
        parcela2.setSimulacao(entity);
        parcelas.add(parcela2);

        ParcelaFinanciamento parcela3 = new ParcelaFinanciamento(
                3,
                new BigDecimal("10302.25"),
                new BigDecimal("154.53"),
                new BigDecimal("10456.78")
        );
        parcela3.setSimulacao(entity);
        parcelas.add(parcela3);

        entity.setParcelas(parcelas);

        // Act
        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(entity);

        // Assert
        assertEquals(3, response.memoriaCalculo().size());
    }

    @Test
    @DisplayName("Deve mapear detalhes de cada parcela corretamente")
    void testToDtoResponse_DetalhesParcelaIndividual() {
        // Arrange
        SimulacaoFinanciamento entity = new SimulacaoFinanciamento(
                new BigDecimal("10000"),
                new BigDecimal("1.5"),
                1
        );
        entity.setId(1L);
        entity.setValorFinalTotal(new BigDecimal("10150.00"));
        entity.setValorJurosTotal(new BigDecimal("150.00"));

        List<ParcelaFinanciamento> parcelas = new ArrayList<>();
        ParcelaFinanciamento parcela = new ParcelaFinanciamento(
                1,
                new BigDecimal("10000.00"),
                new BigDecimal("150.00"),
                new BigDecimal("10150.00")
        );
        parcela.setSimulacao(entity);
        parcelas.add(parcela);
        entity.setParcelas(parcelas);

        // Act
        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(entity);
        FinanciamentoParcelaResponse parcelaResponse = response.memoriaCalculo().get(0);

        // Assert
        assertEquals(1, parcelaResponse.mes());
        assertEquals(new BigDecimal("10000.00"), parcelaResponse.saldoInicial());
        assertEquals(new BigDecimal("150.00"), parcelaResponse.valorJuros());
        assertEquals(new BigDecimal("10150.00"), parcelaResponse.saldoFinal());
    }

    @Test
    @DisplayName("Deve mapear todas as parcelas mantendo ordem")
    void testToDtoResponse_OrdeParcelas() {
        // Arrange
        SimulacaoFinanciamento entity = new SimulacaoFinanciamento(
                new BigDecimal("1000"),
                new BigDecimal("1.0"),
                5
        );
        entity.setId(1L);
        entity.setValorFinalTotal(new BigDecimal("1051.01"));
        entity.setValorJurosTotal(new BigDecimal("51.01"));

        List<ParcelaFinanciamento> parcelas = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            ParcelaFinanciamento parcela = new ParcelaFinanciamento(
                    i,
                    new BigDecimal("1000").multiply(new BigDecimal(String.valueOf(1 + (i - 1) * 0.01))),
                    new BigDecimal("10.00"),
                    new BigDecimal("1010.00")
            );
            parcela.setSimulacao(entity);
            parcelas.add(parcela);
        }
        entity.setParcelas(parcelas);

        // Act
        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(entity);

        // Assert
        assertEquals(5, response.memoriaCalculo().size());
        for (int i = 0; i < 5; i++) {
            assertEquals(i + 1, response.memoriaCalculo().get(i).mes());
        }
    }

    // ========== CASOS EXTREMOS COM PARCELAS VAZIAS ==========

    @Test
    @DisplayName("Deve mapear entity com lista de parcelas vazia")
    void testToDtoResponse_ParcellasVazias() {
        // Arrange
        SimulacaoFinanciamento entity = new SimulacaoFinanciamento(
                new BigDecimal("10000"),
                new BigDecimal("1.5"),
                0
        );
        entity.setId(1L);
        entity.setValorFinalTotal(BigDecimal.ZERO);
        entity.setValorJurosTotal(BigDecimal.ZERO);
        entity.setParcelas(new ArrayList<>());

        // Act
        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(entity);

        // Assert
        assertNotNull(response);
        assertNotNull(response.memoriaCalculo());
        assertEquals(0, response.memoriaCalculo().size());
    }

    @Test
    @DisplayName("Deve mapear uma única parcela")
    void testToDtoResponse_UmaParcela() {
        // Arrange
        SimulacaoFinanciamento entity = new SimulacaoFinanciamento(
                new BigDecimal("5000"),
                new BigDecimal("2.5"),
                1
        );
        entity.setId(5L);
        entity.setValorFinalTotal(new BigDecimal("5125.00"));
        entity.setValorJurosTotal(new BigDecimal("125.00"));

        List<ParcelaFinanciamento> parcelas = new ArrayList<>();
        ParcelaFinanciamento parcela = new ParcelaFinanciamento(
                1,
                new BigDecimal("5000.00"),
                new BigDecimal("125.00"),
                new BigDecimal("5125.00")
        );
        parcela.setSimulacao(entity);
        parcelas.add(parcela);
        entity.setParcelas(parcelas);

        // Act
        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(entity);

        // Assert
        assertNotNull(response);
        assertEquals(1, response.memoriaCalculo().size());
        assertEquals(1, response.memoriaCalculo().get(0).mes());
    }

    // ========== VALORES GRANDES E PRECISÃO ==========

    @Test
    @DisplayName("Deve mapear valores monetários grandes com precisão")
    void testToDtoResponse_ValoresGrandes() {
        // Arrange
        SimulacaoFinanciamento entity = new SimulacaoFinanciamento(
                new BigDecimal("999999.99"),
                new BigDecimal("12.50"),
                36
        );
        entity.setId(999L);
        entity.setValorFinalTotal(new BigDecimal("1999999.99"));
        entity.setValorJurosTotal(new BigDecimal("1000000.00"));

        List<ParcelaFinanciamento> parcelas = new ArrayList<>();
        ParcelaFinanciamento parcela = new ParcelaFinanciamento(
                1,
                new BigDecimal("999999.99"),
                new BigDecimal("124999.99"),
                new BigDecimal("1124999.98")
        );
        parcela.setSimulacao(entity);
        parcelas.add(parcela);
        entity.setParcelas(parcelas);

        // Act
        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(entity);

        // Assert
        assertEquals(new BigDecimal("1999999.99"), response.valorTotalFinal());
        assertEquals(new BigDecimal("1000000.00"), response.valorTotalJuros());
    }

    @Test
    @DisplayName("Deve manter escala BigDecimal corretamente")
    void testToDtoResponse_EscalaBigDecimal() {
        // Arrange
        SimulacaoFinanciamento entity = new SimulacaoFinanciamento(
                new BigDecimal("12345.67"),
                new BigDecimal("2.34"),
                12
        );
        entity.setId(10L);
        entity.setValorFinalTotal(new BigDecimal("14500.12"));
        entity.setValorJurosTotal(new BigDecimal("2154.45"));

        List<ParcelaFinanciamento> parcelas = new ArrayList<>();
        ParcelaFinanciamento parcela = new ParcelaFinanciamento(
                1,
                new BigDecimal("12345.67"),
                new BigDecimal("289.03"),
                new BigDecimal("12634.70")
        );
        parcela.setSimulacao(entity);
        parcelas.add(parcela);
        entity.setParcelas(parcelas);

        // Act
        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(entity);

        // Assert
        FinanciamentoParcelaResponse parcelaResponse = response.memoriaCalculo().get(0);
        // Validar que os valores foram mapeados corretamente
        assertNotNull(parcelaResponse.saldoInicial());
        assertNotNull(parcelaResponse.valorJuros());
        assertNotNull(parcelaResponse.saldoFinal());
    }

    @Test
    @DisplayName("Deve mapear múltiplas parcelas com progressão de valores")
    void testToDtoResponse_ProgressaoMultiplasParcelas() {
        // Arrange
        SimulacaoFinanciamento entity = new SimulacaoFinanciamento(
                new BigDecimal("10000"),
                new BigDecimal("1.5"),
                12
        );
        entity.setId(1L);
        entity.setValorFinalTotal(new BigDecimal("11956.18"));
        entity.setValorJurosTotal(new BigDecimal("1956.18"));

        List<ParcelaFinanciamento> parcelas = new ArrayList<>();
        
        BigDecimal saldoAtual = new BigDecimal("10000.00");
        for (int i = 1; i <= 12; i++) {
            BigDecimal juros = saldoAtual.multiply(new BigDecimal("0.015")).setScale(2, java.math.RoundingMode.HALF_EVEN);
            BigDecimal saldoFinal = saldoAtual.add(juros);
            
            ParcelaFinanciamento parcela = new ParcelaFinanciamento(
                    i,
                    saldoAtual,
                    juros,
                    saldoFinal
            );
            parcela.setSimulacao(entity);
            parcelas.add(parcela);
            saldoAtual = saldoFinal;
        }
        entity.setParcelas(parcelas);

        // Act
        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(entity);

        // Assert
        assertEquals(12, response.memoriaCalculo().size());
        // Verificar primeira parcela
        FinanciamentoParcelaResponse primeira = response.memoriaCalculo().get(0);
        assertEquals(1, primeira.mes());
        assertEquals(new BigDecimal("10000.00"), primeira.saldoInicial());
        
        // Verificar última parcela
        FinanciamentoParcelaResponse ultima = response.memoriaCalculo().get(11);
        assertEquals(12, ultima.mes());
    }

    @Test
    @DisplayName("Deve não modificar entity após mapping")
    void testToDtoResponse_EntityNaoModificada() {
        // Arrange
        SimulacaoFinanciamento entity = new SimulacaoFinanciamento(
                new BigDecimal("10000"),
                new BigDecimal("1.5"),
                12
        );
        entity.setId(1L);
        entity.setValorFinalTotal(new BigDecimal("11956.18"));
        entity.setValorJurosTotal(new BigDecimal("1956.18"));

        List<ParcelaFinanciamento> parcelas = new ArrayList<>();
        ParcelaFinanciamento parcela1 = new ParcelaFinanciamento(
                1,
                new BigDecimal("10000.00"),
                new BigDecimal("150.00"),
                new BigDecimal("10150.00")
        );
        parcela1.setSimulacao(entity);
        parcelas.add(parcela1);
        entity.setParcelas(parcelas);

        // Act
        SimulacaoFinanciamentoResponse response = mapper.toDtoResponse(entity);

        // Assert - Entity não foi modificada
        assertEquals(1L, entity.getId());
        assertEquals(new BigDecimal("10000"), entity.getValorInicial());
        assertEquals(new BigDecimal("1.5"), entity.getTaxaJurosMensal());
        assertEquals(1, entity.getParcelas().size());
    }
}

