package br.desafio.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name="TB_PARCELA")
public class ParcelaFinanciamento extends PanacheEntity {
//(Mês, Saldo Inicial, Juro, Saldo Final).

    private Integer mes;
    private BigDecimal saldoInicial;
    private BigDecimal juros;
    private BigDecimal saldoFinal;
    @ManyToOne
    @JoinColumn(name = "simulacao_id", nullable = false)
    private SimulacaoFinanciamento simulacao;

    public SimulacaoFinanciamento getSimulacao() {
        return simulacao;
    }

    public void setSimulacao(SimulacaoFinanciamento simulacao) {
        this.simulacao = simulacao;
    }

    public ParcelaFinanciamento(){

    }
    public ParcelaFinanciamento(Integer mes, BigDecimal saldoInicial, BigDecimal juros, BigDecimal saldoFinal) {
        this.mes = mes;
        this.saldoInicial = saldoInicial;
        this.juros = juros;
        this.saldoFinal = saldoFinal;
    }


    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public BigDecimal getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(BigDecimal saldoInicial) {
        this.saldoInicial = saldoInicial;
    }

    public BigDecimal getJuros() {
        return juros;
    }

    public void setJuros(BigDecimal juros) {
        this.juros = juros;
    }

    public BigDecimal getSaldoFinal() {
        return saldoFinal;
    }

    public void setSaldoFinal(BigDecimal saldoFinal) {
        this.saldoFinal = saldoFinal;
    }
}


