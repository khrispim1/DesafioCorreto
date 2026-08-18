package br.desafio.repository;

import br.desafio.entity.SimulacaoFinanciamento;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class FinanciamentoRepository implements PanacheRepository<SimulacaoFinanciamento> {



}
