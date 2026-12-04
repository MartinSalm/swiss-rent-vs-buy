-- Verified on 2026-12-04. Replaces the RealAdvisor model values of V8 (modelled rent, no definition,
-- about 4.3 % gross yield, above every documented source) with an official rent and listing prices.
--
-- MARKET_RENT_PER_M2_MONTHLY: estimated net monthly rent per m2 for a new lease (what a renter signing today pays).
--   Source: OFS Relevé structurel, published by Statistique Vaud (net rent, without charges), 4-room flats.
--   Canton: lease shorter than 2 years, 2024: CHF 2'074 (Loyer_moyen_duree_piece.xlsx).
--     Surface: 4-room flats rent for about CHF 17.5 per m2 (Numerus 8/2026) for an average rent of CHF 1'807 (2024),
--     so 1'807 / 17.5 = 103.26 m2. Canton value: 2'074 / 103.26 = 20.09 CHF/m2.
--   Commune: mean rent of 4-room flats, all leases, pooled 2020-2024 (loyer_moyen_communes_pieces_vd.xlsx, communes
--     above 5'000 inhabitants with at least 50 observations), scaled to a 2024 new lease with the canton ratio
--     2'074 / 1'760.2 (canton 4-room mean of 2020-2024: 1'726, 1'722, 1'752, 1'794, 1'807), then / 103.26 m2.
--     Commune value = commune rent x 0.01141108.
--   Official rents cover the whole rented stock, older on average than flats for sale: a lower bound for a
--   comparable flat (Numerus 8/2026: short leases are closer to current market prices).
-- MARKET_PRICE_PER_M2: Neho (Lookmove listings), median asking price per m2 of apartments, updated 2026-10-31.
--   Canton: CHF 10'569. Communes: the commune page https://neho.ch/fr/prix-m2-<commune>.
-- Saint-Prex and Blonay - Saint-Légier have no Neho apartment median ("Pas assez de données"):
-- like the other communes, they use the canton values.

INSERT INTO parameter (code, canton_code, commune_bfs_number, value, unit, effective_from, source_url, source_kind) VALUES
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', NULL, 20.09, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/Loyer_moyen_duree_piece.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', NULL, 10569, 'CHF', DATE '2026-12-04', 'https://neho.ch/en/price-m2-vaud-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5401, 17.30, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5401, 7065, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-aigle', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5402, 15.94, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5402, 6956, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-bex', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5409, 17.66, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5409, 8203, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-ollon', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5414, 17.69, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5414, 8518, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-villeneuve-vd', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5518, 20.38, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5518, 9836, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-echallens', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5568, 13.89, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5568, 4181, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-sainte-croix', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5583, 20.60, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5583, 11363, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-crissier', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5584, 19.79, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5584, 12121, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-epalinges', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5586, 19.56, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5586, 14625, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-lausanne', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5587, 24.56, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5587, 11754, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-le-mont-sur-lausanne', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5589, 18.98, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5589, 13379, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-prilly', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5590, 23.35, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5590, 15714, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-pully', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5591, 17.97, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5591, 11833, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-renens-vd', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5606, 25.47, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5606, 14157, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-lutry', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5613, 22.69, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5613, 14214, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-bourg-en-lavaux', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5624, 20.47, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5624, 12222, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-bussigny', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5627, 19.63, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5627, 11935, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-chavannes-pres-renens', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5635, 20.05, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5635, 13058, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-ecublens-vd', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5642, 21.40, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5642, 11805, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-morges', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5643, 20.88, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5643, 11071, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-preverenges', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5648, 27.53, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5648, 15441, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-saint-sulpice-vd', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5678, 16.75, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5678, 7738, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-moudon', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5721, 22.47, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5721, 11619, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-gland', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5724, 22.55, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5724, 13962, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-nyon', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5749, 19.41, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5749, 9027, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-chavornay', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5757, 17.89, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5757, 7802, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-orbe', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5805, 19.30, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5805, 7884, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-oron', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5822, 15.01, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5822, 7191, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-payerne', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5861, 24.72, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5861, 16790, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-rolle', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5886, 19.65, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5886, 10695, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-montreux', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5889, 20.19, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5889, 13831, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-la-tour-de-peilz', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5890, 18.84, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5890, 10949, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-vevey', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 5938, 16.92, 'CHF', DATE '2026-12-04', 'https://www.vd.ch/fileadmin/user_upload/organisation/dfin/statvd/Dom_09/Tableaux/loyer_moyen_communes_pieces_vd.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 5938, 9171, 'CHF', DATE '2026-12-04', 'https://neho.ch/fr/prix-m2-yverdon-les-bains', 'PRIVATE');
