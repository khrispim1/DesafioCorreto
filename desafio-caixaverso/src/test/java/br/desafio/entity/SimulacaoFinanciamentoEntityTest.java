package br.desafio.entity;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes unitários para entidades")
class SimulacaoFinanciamentoEntityTest {

    @Test
    @DisplayName("Deve criar SimulacaoFinanciamento com construtor padrão")
    void testSimulacaoFinanciamento_ConstrurPadrao() {
        // Act
        SimulacaoFinanciamento simulacao = new SimulacaoFinanciamento();

        // Assert
        assertNotNull(simulacao);
        assertNull(simulacao.getId());
        assertNull(simulacao.getValorInicial());
        assertNull(simulacao.getTaxaJurosMensal());
        assertNull(simulacao.getPrazoTotal());
    }

    @Test
    @DisplayName("Deve criar SimulacaoFinanciamento com construtor parametrizado")
    void testSimulacaoFinanciamento_ConstrurParametrizado() {
        // Arrange
        BigDecimal valorInicial = new BigDecimal("10000");
        BigDecimal taxaJuros = new BigDecimal("1.5");
        Integer prazo = 12;

        // Act
        SimulacaoFinanciamento simulacao = new SimulacaoFinanciamento(valorInicial, taxaJuros, prazo);

        // Assert
        assertEquals(valorInicial, simulacao.getValorInicial());
        assertEquals(taxaJuros, simulacao.getTaxaJurosMensal());
        assertEquals(prazo, simulacao.getPrazoTotal());
        assertNotNull(simulacao.getDtCriacao());
    }

    @Test
    @DisplayName("Deve settar e gettar ID")
    void testSimulacaoFinanciamento_SetGetId() {
        // Arrange
        SimulacaoFinanciamento simulacao = new SimulacaoFinanciamento();
        Long id = 42L;

        // Act
        simulacao.setId(id);

        // Assert
        assertEquals(id, simulacao.getId());
    }

    @Test
    @DisplayName("Deve settar e gettar valorInicial")
    void testSimulacaoFinanciamento_SetGetValorInicial() {
        // Arrange
        SimulacaoFinanciamento simulacao = new SimulacaoFinanciamento();
        BigDecimal valor = new BigDecimal("15000");

        // Act
        simulacao.setValorInicial(valor);

        // Assert
        assertEquals(valor, simulacao.getValorInicial());
    }

    @Test
    @DisplayName("Deve settar e gettar taxaJurosMensal")
    void testSimulacaoFinanciamento_SetGetTaxaJurosMensal() {
        // Arrange
        SimulacaoFinanciamento simulacao = new SimulacaoFinanciamento();
        BigDecimal taxa = new BigDecimal("2.5");

        // Act
        simulacao.setTaxaJurosMensal(taxa);

        // Assert
        assertEquals(taxa, simulacao.getTaxaJurosMensal());
    }

    @Test
    @DisplayName("Deve settar e gettar valorFinalTotal")
    void testSimulacaoFinanciamento_SetGetValorFinalTotal() {
        // Arrange
        SimulacaoFinanciamento simulacao = new SimulacaoFinanciamento();
        BigDecimal valorFinal = new BigDecimal("12500");

        // Act
        simulacao.setValorFinalTotal(valorFinal);

        // Assert
        assertEquals(valorFinal, simulacao.getValorFinalTotal());
    }

    @Test
    @DisplayName("Deve settar e gettar valorJurosTotal")
    void testSimulacaoFinanciamento_SetGetValorJurosTotal() {
        // Arrange
        SimulacaoFinanciamento simulacao = new SimulacaoFinanciamento();
        BigDecimal jurosTotal = new BigDecimal("2500");

        // Act
        simulacao.setValorJurosTotal(jurosTotal);

        // Assert
        assertEquals(jurosTotal, simulacao.getValorJurosTotal());
    }

    @Test
    @DisplayName("Deve settar e gettar prazoTotal")
    void testSimulacaoFinanciamento_SetGetPrazoTotal() {
        // Arrange
        SimulacaoFinanciamento simulacao = new SimulacaoFinanciamento();
        Integer prazo = 24;

        // Act
        simulacao.setPrazoTotal(prazo);

        // Assert
        assertEquals(prazo, simulacao.getPrazoTotal());
    }

    @Test
    @DisplayName("Deve settar e gettar dtCriacao")
    void testSimulacaoFinanciamento_SetGetDtCriacao() {
        // Arrange
        SimulacaoFinanciamento simulacao = new SimulacaoFinanciamento();
        LocalDateTime dt = LocalDateTime.now();

        // Act
        simulacao.setDtCriacao(dt);

        // Assert
        assertEquals(dt, simulacao.getDtCriacao());
    }

    @Test
    @DisplayName("Deve settar e gettar parcelas")
    void testSimulacaoFinanciamento_SetGetParcelas() {
        // Arrange
        SimulacaoFinanciamento simulacao = new SimulacaoFinanciamento();
        List<ParcelaFinanciamento> parcelas = new ArrayList<>();

        // Act
        simulacao.setParcelas(parcelas);

        // Assert
        assertEquals(parcelas, simulacao.getParcelas());
    }

    @Test
    @DisplayName("Deve criar ParcelaFinanciamento com construtor padrão")
    void testParcelaFinanciamento_ConstrurPadrao() {
        // Act
        ParcelaFinanciamento parcela = new ParcelaFinanciamento();

        // Assert
        assertNotNull(parcela);
        assertNull(parcela.getMes());
        assertNull(parcela.getSaldoInicial());
        assertNull(parcela.getJuros());
        assertNull(parcela.getSaldoFinal());
    }

    @Test
    @DisplayName("Deve criar ParcelaFinanciamento com construtor parametrizado")
    void testParcelaFinanciamento_ConstrurParametrizado() {
        // Arrange
        Integer mes = 1;
        BigDecimal saldoInicial = new BigDecimal("10000");
        BigDecimal juros = new BigDecimal("150");
        BigDecimal saldoFinal = new BigDecimal("10150");

        // Act
        ParcelaFinanciamento parcela = new ParcelaFinanciamento(mes, saldoInicial, juros, saldoFinal);

        // Assert
        assertEquals(mes, parcela.getMes());
        assertEquals(saldoInicial, parcela.getSaldoInicial());
        assertEquals(juros, parcela.getJuros());
        assertEquals(saldoFinal, parcela.getSaldoFinal());
    }

    @Test
    @DisplayName("Deve settar e gettar mes")
    void testParcelaFinanciamento_SetGetMes() {
        // Arrange
        ParcelaFinanciamento parcela = new ParcelaFinanciamento();
        Integer mes = 5;

        // Act
        parcela.setMes(mes);

        // Assert
        assertEquals(mes, parcela.getMes());
    }

    @Test
    @DisplayName("Deve settar e gettar saldoInicial")
    void testParcelaFinanciamento_SetGetSaldoInicial() {
        // Arrange
        ParcelaFinanciamento parcela = new ParcelaFinanciamento();
        BigDecimal saldo = new BigDecimal("10500");

        // Act
        parcela.setSaldoInicial(saldo);

        // Assert
        assertEquals(saldo, parcela.getSaldoInicial());
    }

    @Test
    @DisplayName("Deve settar e gettar juros")
    void testParcelaFinanciamento_SetGetJuros() {
        // Arrange
        ParcelaFinanciamento parcela = new ParcelaFinanciamento();
        BigDecimal juros = new BigDecimal("157.50");

        // Act
        parcela.setJuros(juros);

        // Assert
        assertEquals(juros, parcela.getJuros());
    }

    @Test
    @DisplayName("Deve settar e gettar saldoFinal")
    void testParcelaFinanciamento_SetGetSaldoFinal() {
        // Arrange
        ParcelaFinanciamento parcela = new ParcelaFinanciamento();
        BigDecimal saldo = new BigDecimal("10657.50");

        // Act
        parcela.setSaldoFinal(saldo);

        // Assert
        assertEquals(saldo, parcela.getSaldoFinal());
    }

    @Test
    @DisplayName("Deve settar e gettar simulacao")
    void testParcelaFinanciamento_SetGetSimulacao() {
        // Arrange
        ParcelaFinanciamento parcela = new ParcelaFinanciamento();
        SimulacaoFinanciamento simulacao = new SimulacaoFinanciamento(
                new BigDecimal("10000"),
                new BigDecimal("1.5"),
                12
        );

        // Act
        parcela.setSimulacao(simulacao);

        // Assert
        assertEquals(simulacao, parcela.getSimulacao());
    }
}

