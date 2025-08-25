package caixa.hackaton.repository;

import caixa.hackaton.model.dbHack.Produto;
import io.quarkus.hibernate.orm.PersistenceUnit;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped

public class ProdutoDAO implements PanacheRepository<Produto> {
//    public List<Produto> findByVehicleAndDateRange(Long vehicleId, LocalDate start, LocalDate end) {
//        return find("vehicleId = ?1 AND startDate BETWEEN ?2 AND ?3", vehicleId, start, end).list();
//    }
}
