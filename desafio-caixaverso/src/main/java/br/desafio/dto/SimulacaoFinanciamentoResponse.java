package br.desafio.dto;

import java.math.BigDecimal;
import java.util.List;

public record SimulacaoFinanciamentoResponse(

        Long id,
        BigDecimal valorTotalFinal,
        BigDecimal valorTotalJuros,
        List<FinanciamentoParcelaResponse> memoriaCalculo
) {
}
