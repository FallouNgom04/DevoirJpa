package sn.edu.ept.multiboutiques.model.common;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Embeddable
public class Adresse implements Serializable {

    @Column(length = 120)
    private String rue;

    @Column(length = 120)
    private String complement;

    @Column(name = "code_postal", length = 20)
    private String codePostal;

    @Column(length = 80)
    private String ville;

    @Column(length = 80)
    private String pays;

    @Column(length = 30)
    private String telephone;

    private Double latitude;

    private Double longitude;
}
