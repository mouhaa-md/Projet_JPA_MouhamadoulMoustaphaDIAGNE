package sn.ept.testjpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import sn.ept.testjpa.entities.Actor;

import java.util.List;

/** I-5) Affiche la liste des acteurs de la table stock.actor. */
public class ListActeur {

    public static void main(String[] args) {
        try (EntityManagerFactory emf = JpaUtil.creerFactory();
             EntityManager em = emf.createEntityManager()) {

            List<Actor> acteurs = em.createQuery(
                    "select a from Actor a order by a.lastName, a.firstName, a.id", Actor.class)
                    .getResultList();

            System.out.printf("%-5s %-15s %-15s%n", "ID", "PRENOM", "NOM");
            System.out.println("-".repeat(36));
            for (Actor a : acteurs) {
                System.out.printf("%-5d %-15s %-15s%n", a.getId(), a.getFirstName(), a.getLastName());
            }
            System.out.println("-".repeat(36));
            System.out.println("Nombre d'acteurs : " + acteurs.size());
        }
    }
}
