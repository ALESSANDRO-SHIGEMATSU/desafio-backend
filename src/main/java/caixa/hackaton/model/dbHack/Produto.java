package caixa.hackaton.model.dbHack;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table (name = "PRODUTO")
public class Produto {
    @Id
    @Column(name = "CO_PRODUTO")
    private Long codigoProduto;

    @Column(name = "NO_PRODUTO")
    private String nomeProduto;

    @Column(name = "PC_TAXA_JUROS")
    private BigDecimal taxaDeJuros;

    @Column(name = "NU_MINIMO_MESES")
    private Short minimoMeses;

    @Column(name = "NU_MAXIMO_MESES")
    private Short maximoMeses;

    @Column(name = "VR_MINIMO")
    private BigDecimal valorMinimo;

    @Column(name = "VR_MAXIMO")
    private BigDecimal valorMaximo;
}