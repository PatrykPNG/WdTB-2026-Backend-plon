-- LAB 04 · P3: dodatkowe dane tylko dla testu P3 (data.sql zostaje bez zmian).
-- Drugi działkowiec w ROD Malwa (ogród 1): Kuba (konto 2, jeszcze bez działkowca, @OneToOne).
-- Malwa ma wtedy 2 działkowców i 300 + 200 = 500 m², więc grupowanie i sortowanie mają co pokazać.
insert into gardener (full_name, phone, plot_number, plot_area_m2, user_account_id, allotment_garden_id) values
    ('Kuba Nowak', null, '28', 200, 2, 1);
