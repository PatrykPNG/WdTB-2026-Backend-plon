-- LAB 04 · P1: dodatkowe dane tylko dla testu P1 (data.sql zostaje bez zmian).
-- Druga rezerwacja oferty 1 (Pomidory malinowe), Kuba (konto 2), z WCZEŚNIEJSZĄ datą odbioru niż ta z data.sql;
-- dostaje wyższe id, więc test sprawdza sortowanie po dacie, a nie kolejność wstawienia.
insert into reservation (quantity_kg, pickup_date, picked_up, offer_id, user_account_id) values
    (1.00, '2026-08-13', false, 1, 2);
