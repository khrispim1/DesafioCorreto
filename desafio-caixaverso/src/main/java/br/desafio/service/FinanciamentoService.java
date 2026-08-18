package br.desafio.service;

import br.desafio.dto.SimulacaoFinanciamentoRequest;
import br.desafio.entity.ParcelaFinanciamento;
import br.desafio.entity.SimulacaoFinanciamento;
import br.desafio.exception.EntradaInvalidaException;
import br.desafio.exception.ParametroInvalidoException;
import br.desafio.exception.SimulacaoNaoEncontradaException;
import br.desafio.repository.FinanciamentoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@ApplicationScoped
public class FinanciamentoService {

    @Inject
    FinanciamentoRepository repository;


    private void validarEntrada(SimulacaoFinanciamentoRequest request){
        if (Objects.isNull(request.prazoMeses()) || request.prazoMeses() <= 0){

            throw new EntradaInvalidaException("Prazo em meses é obrigatório e deve ser maior que zero.");
        }

        if (Objects.isNull(request.taxaJurosMensal()) || request.taxaJurosMensal().compareTo(BigDecimal.ZERO)<=0){


            throw new EntradaInvalidaException("Taxa de juros mensal é obrigatória e deve ser maior que zero.");
        }

        if (Objects.isNull(request.valorInicial()) || request.valorInicial().compareTo(BigDecimal.ZERO)<=0){

            throw new EntradaInvalidaException("Valor de financiamento é obrigatório e deve ser maior que zero.");
        }

    }

    @Transactional
    public SimulacaoFinanciamento criaSimulacao(SimulacaoFinanciamentoRequest request) {

        validarEntrada(request);

        SimulacaoFinanciamento simulacao  = new SimulacaoFinanciamento(
                request.valorInicial(),
                request.taxaJurosMensal(),
                request.prazoMeses()
        );

        List<ParcelaFinanciamento> parcelas  = calcularParcelas(
                request.valorInicial(),
                request.taxaJurosMensal(),
                request.prazoMeses()
        );
        simulacao.setParcelas(parcelas);
        parcelas.forEach(parcela-> parcela.setSimulacao(simulacao));
        calcularTotais(simulacao);

        repository.persist(simulacao);

        return simulacao;
    }

    private void calcularTotais(SimulacaoFinanciamento simulacao) {

        if (simulacao.getParcelas() == null || simulacao.getParcelas().isEmpty()) {
            simulacao.setValorFinalTotal(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN));
            simulacao.setValorJurosTotal(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN));
            return;
        }

        ParcelaFinanciamento ultimaParcela = simulacao.getParcelas().get(simulacao.getParcelas().size() - 1);
        simulacao.setValorFinalTotal(ultimaParcela.getSaldoFinal());

        BigDecimal totalJuros = simulacao.getParcelas().stream()
                .map(ParcelaFinanciamento::getJuros)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        simulacao.setValorJurosTotal(totalJuros.setScale(2, RoundingMode.HALF_EVEN));
    }

    private List<ParcelaFinanciamento> calcularParcelas(BigDecimal valorInicial, BigDecimal taxaJurosMensal, Integer prazoMeses){
        List<ParcelaFinanciamento> parcelas = new ArrayList<>();
        BigDecimal valorAtual = valorInicial;


        for (int mes = 1; mes<=prazoMeses; mes++){

            BigDecimal valorJuros = calcularJuros(valorAtual, taxaJurosMensal);
            BigDecimal valorFinal = valorAtual.add(valorJuros);

            ParcelaFinanciamento parcela = new ParcelaFinanciamento(
                mes,
                valorAtual,
                valorJuros,
                valorFinal
            );

            parcelas.add(parcela);
            valorAtual = valorFinal;
        }

        return parcelas;
    }

    private BigDecimal calcularJuros(BigDecimal valorAtual, BigDecimal taxaJurosMensal){

        BigDecimal taxaPercentual = taxaJurosMensal.divide(new BigDecimal("100"),10, RoundingMode.HALF_EVEN);
        BigDecimal juros = valorAtual.multiply(taxaPercentual);
        return juros.setScale(2,RoundingMode.HALF_EVEN);
    }


    public SimulacaoFinanciamento consultaSimulacao(Long id) {
        if (Objects.isNull(id)){
            throw new ParametroInvalidoException("ID não informado para consulta.");
        }

        SimulacaoFinanciamento simulacaoFinanciamento = repository.findById(id);

        if (Objects.isNull(simulacaoFinanciamento)){
            throw new SimulacaoNaoEncontradaException("Simulação não encontrada com o ID informado: " + id);
        }

        return simulacaoFinanciamento;
    }
}
