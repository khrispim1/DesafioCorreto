package br.desafio.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name="TB_FINANCIAMENTO")
public class SimulacaoFinanciamento extends PanacheEntity {

    private Long id;
    private BigDecimal valorInicial;
    private BigDecimal taxaJurosMensal;
    private BigDecimal valorFinalTotal;
    private BigDecimal valorJurosTotal;
    private Integer prazoTotal;
    private LocalDateTime dtCriacao;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "simulacao")
    private List<ParcelaFinanciamento> parcelas;

    public BigDecimal getValorFinalTotal() {
        return valorFinalTotal;
    }

    public void setValorFinalTotal(BigDecimal valorFinalTotal) {
        this.valorFinalTotal = valorFinalTotal;
    }

    public BigDecimal getValorJurosTotal() {
        return valorJurosTotal;
    }

    public void setValorJurosTotal(BigDecimal valorJurosTotal) {
        this.valorJurosTotal = valorJurosTotal;
    }

    public List<ParcelaFinanciamento> getParcelas() {
        return parcelas;
    }

    public void setParcelas(List<ParcelaFinanciamento> parcelas) {
        this.parcelas = parcelas;
    }

    public SimulacaoFinanciamento(){

    }

    public SimulacaoFinanciamento(BigDecimal valorInicial, BigDecimal taxaJurosMensal, Integer prazoTotal) {
        this.dtCriacao=LocalDateTime.now();
        this.valorInicial = valorInicial;
        this.taxaJurosMensal = taxaJurosMensal;
        this.prazoTotal = prazoTotal;

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getValorInicial() {
        return valorInicial;
    }

    public void setValorInicial(BigDecimal valorInicial) {
        this.valorInicial = valorInicial;
    }

    public BigDecimal getTaxaJurosMensal() {
        return taxaJurosMensal;
    }

    public void setTaxaJurosMensal(BigDecimal taxaJurosMensal) {
        this.taxaJurosMensal = taxaJurosMensal;
    }

    public Integer getPrazoTotal() {
        return prazoTotal;
    }

    public void setPrazoTotal(Integer prazoTotal) {
        this.prazoTotal = prazoTotal;
    }

    public LocalDateTime getDtCriacao() {
        return dtCriacao;
    }

    public void setDtCriacao(LocalDateTime dtCriacao) {
        this.dtCriacao = dtCriacao;
    }
}
