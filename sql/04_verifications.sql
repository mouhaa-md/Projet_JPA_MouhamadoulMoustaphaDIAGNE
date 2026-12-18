-- I-3) Le film est visible dans la vue et dans la table film_text
SELECT table_schema, table_name, table_type FROM information_schema.tables
WHERE table_schema = 'stock' AND table_name IN ('film', 'film_list', 'film_text');

SELECT trigger_name, action_timing, event_manipulation, event_object_table
FROM information_schema.triggers WHERE trigger_schema = 'stock';

SELECT FID, title, category, price, length, rating, actors FROM stock.film_list WHERE title = 'TOUKI BOUKI';
SELECT film_id, title, description FROM stock.film_text WHERE title = 'TOUKI BOUKI';
