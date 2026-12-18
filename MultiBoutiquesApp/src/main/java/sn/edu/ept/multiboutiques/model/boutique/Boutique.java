package sn.edu.ept.multiboutiques.model.boutique;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import sn.edu.ept.multiboutiques.model.common.Adresse;
import sn.edu.ept.multiboutiques.model.common.BaseEntity;
import sn.edu.ept.multiboutiques.model.enums.TypeBoutique;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "boutiques")
public class Boutique extends BaseEntity {

    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @Column(nullable = false, length = 120)
    private String nom;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TypeBoutique type;

    @Column(nullable = false, length = 10)
    private String devise = "XOF";

    @Column(length = 120)
    private String horaires;

    @Embedded
    private Adresse adresse;

    @OneToMany(mappedBy = "boutique")
    private Set<Affectation> affectations = new HashSet<>();
}