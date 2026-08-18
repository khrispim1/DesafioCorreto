package br.desafio.dto;

import java.math.BigDecimal;

public record FinanciamentoParcelaResponse(

    Integer mes,
    BigDecimal saldoInicial,
    BigDecimal valorJuros,
    BigDecimal saldoFinal
) {
}
