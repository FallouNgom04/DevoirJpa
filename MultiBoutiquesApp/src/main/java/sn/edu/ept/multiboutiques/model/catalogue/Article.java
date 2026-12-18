package sn.edu.ept.multiboutiques.model.catalogue;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import sn.edu.ept.multiboutiques.model.common.BaseEntity;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "articles")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "type_article", length = 30)
public abstract class Article extends BaseEntity {

    @Column(name = "code_barres", nullable = false, unique = true, length = 64)
    private String codeBarres;

    @Column(nullable = false, length = 150)
    private String titre;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "image_url", length = 255)
    private String imageUrl;

    @Column(name = "prix_vente_defaut", nullable = false, precision = 12, scale = 2)
    private BigDecimal prixVenteDefaut;

    @Column(name = "prix_location_defaut", precision = 12, scale = 2)
    private BigDecimal prixLocationDefaut;

    @Column(nullable = false)
    private Boolean louable = false;

    @ManyToMany
    @JoinTable(
            name = "article_categorie",
            joinColumns = @JoinColumn(name = "article_id"),
            inverseJoinColumns = @JoinColumn(name = "categorie_id")
    )
    private Set<Categorie> categories = new HashSet<>();
}
