package sn.ept.testjpa;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Map;

public final class JpaUtil {

    private JpaUtil() {
    }

    /** Les identifiants viennent des variables d'environnement DB_URL, DB_USER et DB_PASSWORD. */
    public static EntityManagerFactory creerFactory() {
        return Persistence.createEntityManagerFactory("boutiquePU", Map.of(
                "jakarta.persistence.jdbc.url", env("DB_URL", "jdbc:mysql://localhost:3306/stock"),
                "jakarta.persistence.jdbc.user", env("DB_USER", "root"),
                "jakarta.persistence.jdbc.password", env("DB_PASSWORD", "")));
    }

    private static String env(String nom, String defaut) {
        String valeur = System.getenv(nom);
        return valeur == null ? defaut : valeur;
    }
}
