package sn.ept.testjpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.metamodel.EntityType;

import java.util.Comparator;

/** Lit une ligne et compte les lignes de chaque entite pour controler que le mapping correspond aux tables. */
public class VerifMapping {

    public static void main(String[] args) {
        try (EntityManagerFactory emf = JpaUtil.creerFactory();
             EntityManager em = emf.createEntityManager()) {

            emf.getMetamodel().getEntities().stream()
                    .sorted(Comparator.comparing(EntityType::getName))
                    .forEach(e -> {
                        em.createQuery("select e from " + e.getName() + " e", Object.class)
                                .setMaxResults(1).getResultList();
                        Long n = em.createQuery("select count(e) from " + e.getName() + " e", Long.class)
                                .getSingleResult();
                        System.out.printf("%-15s %6d lignes%n", e.getName(), n);
                        em.clear();
                    });
        }
    }
}
