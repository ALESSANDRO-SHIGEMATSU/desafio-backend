package caixa.hackaton.repository;

import caixa.hackaton.model.local.Parcela;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ParcelaDAO implements PanacheRepository<Parcela> {


}
