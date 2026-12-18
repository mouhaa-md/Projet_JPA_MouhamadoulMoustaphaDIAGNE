# Projet JEE / JPA

Restauration de la base MySQL d'une boutique de DVD, puis nouvelle solution pour gérer plusieurs boutiques.
École Polytechnique de Thiès, DIC2 2026/2027.

- `sql/` : sauvegarde, insertion d'un film, requêtes de vérification
- `TestJpa/` : entités JPA de la base restaurée, programme `ListActeur`
- `GestionBoutiques/` : nouvelle solution Spring Boot
- `docs/` : énoncé, [rapport](docs/Rapport_Projet_JPA.pdf), schémas et sorties des programmes
- `outils/` : génération du diagramme depuis `information_schema`

## Exécution

Prérequis : MySQL 8, Java 21, Maven. Les commandes `mysql` avec `<` se lancent depuis `cmd` ou Git Bash.

```
mysql -u root -p < sql/01_schema.sql
mysql -u root -p < sql/02_data.sql
mysql -u root -p < sql/03_nouveau_film.sql
```

Définir `DB_USER` et `DB_PASSWORD`, puis :

```
cd TestJpa && mvn compile exec:java
cd GestionBoutiques && mvn spring-boot:run
```

Les schémas de la nouvelle solution sont créés au démarrage. L'API répond sur `http://localhost:8080/api/boutiques`.
