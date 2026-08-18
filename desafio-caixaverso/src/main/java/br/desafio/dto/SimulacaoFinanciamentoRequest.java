package br.desafio.dto;

import java.math.BigDecimal;

public record SimulacaoFinanciamentoRequest(
    BigDecimal valorInicial,
    BigDecimal taxaJurosMensal,
    Integer prazoMeses
) {
}
