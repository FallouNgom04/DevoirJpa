package sn.edu.ept.multiboutiques.model.utilisateur;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "clients")
@DiscriminatorValue("CLIENT")
public class Client extends Utilisateur {

    @Column(name = "code_client", nullable = false, unique = true, length = 40)
    private String codeClient;

    @Column(name = "points_fidelite", nullable = false)
    private Integer pointsFidelite = 0;
}