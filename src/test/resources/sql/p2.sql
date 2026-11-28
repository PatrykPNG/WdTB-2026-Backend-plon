-- LAB 04 · P2: dodatkowe dane tylko dla testu P2 (data.sql zostaje bez zmian).
-- Druga oferta AVAILABLE Oli (gardener 3): bez distinct Ola byłaby w wyniku dwa razy.
-- Oferta AVAILABLE Patryka (gardener 1): w wyniku są dwie różne osoby.
insert into offer (crop_name, quantity_kg, pickup_date, status, street, city, plot_number, gardener_id) values
    ('Jabłka Antonówka',  8.00, '2026-11-20', 'AVAILABLE', 'ul. Polna 8',     'Oława',   '15', 3),
    ('Ogórki gruntowe',   3.00, '2026-08-20', 'AVAILABLE', 'ul. Kwiatowa 12', 'Wrocław', '27', 1);
