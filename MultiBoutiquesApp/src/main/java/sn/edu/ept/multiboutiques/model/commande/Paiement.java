package sn.edu.ept.multiboutiques.model.commande;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import sn.edu.ept.multiboutiques.model.common.BaseEntity;
import sn.edu.ept.multiboutiques.model.enums.ModePaiement;
import sn.edu.ept.multiboutiques.model.enums.StatutPaiement;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "paiements")
public class Paiement extends BaseEntity {

    @Column(name = "reference_transaction", nullable = false, unique = true, length = 80)
    private String referenceTransaction;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal montant;

    @Column(name = "date_paiement", nullable = false)
    private LocalDateTime datePaiement;

    @Enumerated(EnumType.STRING)
    @Column(name = "mode_paiement", nullable = false, length = 30)
    private ModePaiement modePaiement;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutPaiement statut;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "commande_id", nullable = false)
    private Commande commande;
}
