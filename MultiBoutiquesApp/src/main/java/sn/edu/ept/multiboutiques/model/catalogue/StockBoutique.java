package sn.edu.ept.multiboutiques.model.catalogue;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import sn.edu.ept.multiboutiques.model.boutique.Boutique;
import sn.edu.ept.multiboutiques.model.common.BaseEntity;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(
        name = "stocks_boutiques",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_stock_boutique_article",
                columnNames = {"boutique_id", "article_id"}
        )
)
public class StockBoutique extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "article_id", nullable = false)
    private Article article;

    @Column(name = "quantite_disponible", nullable = false)
    private Integer quantiteDisponible = 0;

    @Column(name = "prix_vente_local", precision = 12, scale = 2)
    private BigDecimal prixVenteLocal;

    @Column(name = "prix_location_local", precision = 12, scale = 2)
    private BigDecimal prixLocationLocal;
}
