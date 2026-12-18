package sn.edu.ept.multiboutiques.model.commande;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import sn.edu.ept.multiboutiques.model.boutique.Boutique;
import sn.edu.ept.multiboutiques.model.common.BaseEntity;
import sn.edu.ept.multiboutiques.model.enums.StatutCommande;
import sn.edu.ept.multiboutiques.model.enums.TypeOperation;
import sn.edu.ept.multiboutiques.model.utilisateur.Client;
import sn.edu.ept.multiboutiques.model.utilisateur.Employe;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "commandes")
public class Commande extends BaseEntity {

    @Column(nullable = false, unique = true, length = 50)
    private String reference;

    @Column(name = "date_commande", nullable = false)
    private LocalDateTime dateCommande;

    @Enumerated(EnumType.STRING)
    @Column(name = "type_operation", nullable = false, length = 20)
    private TypeOperation typeOperation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutCommande statut;

    @Column(name = "montant_total", nullable = false, precision = 12, scale = 2)
    private BigDecimal montantTotal;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "boutique_id", nullable = false)
    private Boutique boutique;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employe_id")
    private Employe employe;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LigneCommande> lignes = new ArrayList<>();

    @OneToMany(mappedBy = "commande")
    private List<Paiement> paiements = new ArrayList<>();
}
