package caixa.hackaton.model.local;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="SIMULACAO")
public class Simulacao {
    @Id
    @GeneratedValue
    private Long id;

    @Column(name = "codigo_produto", nullable = false)
    private Long codigoProduto;

    @Column(name = "taxa_juros")
    public BigDecimal taxaJuros;

    @OneToMany(mappedBy = "simulacao", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<Parcela> parcelas = new ArrayList<>();
}
