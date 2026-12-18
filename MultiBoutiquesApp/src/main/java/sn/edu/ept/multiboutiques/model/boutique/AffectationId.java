package sn.edu.ept.multiboutiques.model.boutique;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
@Embeddable
public class AffectationId implements Serializable {

    @Column(name = "employe_id")
    private Long employeId;

    @Column(name = "boutique_id")
    private Long boutiqueId;
}