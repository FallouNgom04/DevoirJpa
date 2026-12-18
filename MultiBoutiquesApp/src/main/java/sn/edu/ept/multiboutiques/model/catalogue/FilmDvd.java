package sn.edu.ept.multiboutiques.model.catalogue;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import sn.edu.ept.multiboutiques.model.enums.Classification;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "films_dvd")
@DiscriminatorValue("FILM_DVD")
public class FilmDvd extends Article {

    @Column(name = "annee_sortie")
    private Integer anneeSortie;

    @Column(name = "duree_minutes")
    private Integer dureeMinutes;

    @Column(nullable = false, length = 40)
    private String langue;

    @Column(name = "langue_originale", length = 40)
    private String langueOriginale;

    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Classification classification;

    @ElementCollection
    @CollectionTable(name = "film_bonus", joinColumns = @JoinColumn(name = "film_id"))
    @Column(name = "bonus", nullable = false, length = 60)
    private Set<String> bonusSpeciaux = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "film_acteur",
            joinColumns = @JoinColumn(name = "film_id"),
            inverseJoinColumns = @JoinColumn(name = "acteur_id")
    )
    private Set<Acteur> acteurs = new HashSet<>();
}
