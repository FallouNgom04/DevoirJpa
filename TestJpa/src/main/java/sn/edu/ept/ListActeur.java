package sn.edu.ept;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import sn.edu.ept.entities.Actor;

public class ListActeur {

    public static void main(String[] args) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("TestJpaPU");
             EntityManager em = emf.createEntityManager()) {

            List<Actor> acteurs = em.createQuery(
                    "SELECT a FROM Actor a ORDER BY a.id", Actor.class)
                    .getResultList();

            System.out.println("=== Liste des acteurs (" + acteurs.size() + ") ===");
            for (Actor a : acteurs) {
                System.out.printf("%d - %s %s%n",
                        a.getId(), a.getFirstName(), a.getLastName());
            }
        }
    }
}