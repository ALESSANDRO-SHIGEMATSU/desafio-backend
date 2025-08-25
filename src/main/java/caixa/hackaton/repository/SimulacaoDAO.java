package caixa.hackaton.repository;

import caixa.hackaton.model.local.Simulacao;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class SimulacaoDAO implements PanacheRepository<Simulacao> {

}
