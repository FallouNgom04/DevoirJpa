package sn.edu.ept.multiboutiques.model.catalogue;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import sn.edu.ept.multiboutiques.model.common.BaseEntity;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "acteurs")
public class Acteur extends BaseEntity {

    @Column(nullable = false, length = 60)
    private String prenom;

    @Column(nullable = false, length = 60)
    private String nom;

    @Column(columnDefinition = "TEXT")
    private String biographie;

    @ManyToMany(mappedBy = "acteurs")
    private Set<FilmDvd> films = new HashSet<>();
}
