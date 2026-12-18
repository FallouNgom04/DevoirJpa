package sn.edu.ept.multiboutiques.model.utilisateur;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import sn.edu.ept.multiboutiques.model.boutique.Affectation;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "employes")
@DiscriminatorValue("EMPLOYE")
public class Employe extends Utilisateur {

    @Column(nullable = false, unique = true, length = 40)
    private String matricule;

    @Column(name = "date_embauche", nullable = false)
    private LocalDate dateEmbauche;

    @Column(length = 80)
    private String poste;

    @OneToMany(mappedBy = "employe")
    private Set<Affectation> affectations = new HashSet<>();
}