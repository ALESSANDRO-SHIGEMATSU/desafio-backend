package caixa.hackaton.model.local;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name="PARCELA")
public class Parcela {

    @Id
    @GeneratedValue
    public Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "simulacao_id")
    public Simulacao simulacao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public TipoParcela tipo; // SAC / PRICE

    @Column(nullable = false)
    public Integer numero;

    @Column(name = "valor_amortizacao", nullable = false)
    public BigDecimal valorAmortizacao;

    @Column(name = "valor_juros", nullable = false)
    public BigDecimal valorJuros;

    @Column(name = "valor_prestacao", nullable = false)
    public BigDecimal valorPrestacao;
}
