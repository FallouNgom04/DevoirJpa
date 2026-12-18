package sn.edu.ept.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@EqualsAndHashCode
@Embeddable
public class FilmActorId implements Serializable {
    private static final long serialVersionUID = 4231098048241100013L;
    @Column(name = "actor_id", nullable = false)
    private Short actorId;

    @Column(name = "film_id", nullable = false)
    private Short filmId;


}