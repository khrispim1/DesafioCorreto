package br.desafio.mapper;

import br.desafio.dto.FinanciamentoParcelaResponse;
import br.desafio.dto.SimulacaoFinanciamentoResponse;
import br.desafio.entity.ParcelaFinanciamento;
import br.desafio.entity.SimulacaoFinanciamento;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class SimulacaoFinanciamentoMapper {

    public SimulacaoFinanciamentoResponse toDtoResponse(SimulacaoFinanciamento entity){
        List<FinanciamentoParcelaResponse> parcelas = entity.getParcelas().stream()
                .map(this::toParcelaResponse)
                .toList();

        return new SimulacaoFinanciamentoResponse(
                entity.getId(),
                entity.getValorFinalTotal(),
                entity.getValorJurosTotal(),
                parcelas
        );

    }

    private FinanciamentoParcelaResponse toParcelaResponse(ParcelaFinanciamento entity){
        return new FinanciamentoParcelaResponse(
                entity.getMes(),
                entity.getSaldoInicial(),
                entity.getJuros(),
                entity.getSaldoFinal()
        );

    }

}
