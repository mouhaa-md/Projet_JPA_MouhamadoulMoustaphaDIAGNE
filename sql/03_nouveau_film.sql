-- I-2) Insertion d'un nouveau film
USE stock;

INSERT INTO stock.film (title, description, release_year, language_id, rental_duration,
                        rental_rate, length, replacement_cost, rating, special_features)
VALUES ('TOUKI BOUKI',
        'Deux jeunes Dakarois, Mory et Anta, cherchent par tous les moyens a embarquer pour Paris',
        1973, 5, 5, 2.99, 85, 18.99, 'PG', 'Trailers,Behind the Scenes');

SET @film = LAST_INSERT_ID();

SELECT film_id, title, release_year, rental_rate FROM stock.film WHERE film_id = @film;
