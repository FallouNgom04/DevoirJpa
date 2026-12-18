package sn.edu.ept.multiboutiques.model.catalogue;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "produits_standards")
@DiscriminatorValue("PRODUIT_STANDARD")
public class ProduitStandard extends Article {

    @Column(length = 80)
    private String marque;

    @Column(name = "reference_fournisseur", length = 80)
    private String referenceFournisseur;

    @Column(name = "garantie_mois")
    private Integer garantieMois;
}
