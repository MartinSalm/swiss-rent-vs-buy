-- Verified on 2026-12-17. Same method as Vaud (V11): official rent of a new lease, median asking price.
--
-- MARKET_RENT_PER_M2_MONTHLY: OCSTAT, table T 05.04.2.03, May 2026, net monthly rent per m2 (without charges),
--   free-market flats with 5 rooms. Geneva counts the kitchen as a room: 5 rooms = 4 rooms elsewhere.
--   Canton: flats let to new tenants during the last 12 months: CHF 25.40.
--   Commune: all leases (the table has no new-lease value per commune and size), scaled to a new lease with the
--     canton ratio 25.40 / 20.35 = 1.24816.
-- MARKET_PRICE_PER_M2: Neho (Lookmove listings), median asking price per m2 of apartments, updated 2026-10-31.
-- Only the communes OCSTAT publishes individually have their own rows; the others use the canton values.

INSERT INTO parameter (code, canton_code, commune_bfs_number, value, unit, effective_from, source_url, source_kind) VALUES
    ('MARKET_RENT_PER_M2_MONTHLY', 'GE', NULL, 25.40, 'CHF', DATE '2026-12-17', 'https://statistique.ge.ch/statistique/tel/domaines/05/05_04/T_05_04_2_03.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GE', NULL, 14734, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-geneve-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'GE', 6608, 25.34, 'CHF', DATE '2026-12-17', 'https://statistique.ge.ch/statistique/tel/domaines/05/05_04/T_05_04_2_03.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GE', 6608, 15522, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-carouge-ge', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'GE', 6612, 23.78, 'CHF', DATE '2026-12-17', 'https://statistique.ge.ch/statistique/tel/domaines/05/05_04/T_05_04_2_03.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GE', 6612, 16697, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-chene-bougeries', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'GE', 6613, 25.34, 'CHF', DATE '2026-12-17', 'https://statistique.ge.ch/statistique/tel/domaines/05/05_04/T_05_04_2_03.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GE', 6613, 12866, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-chene-bourg', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'GE', 6621, 26.96, 'CHF', DATE '2026-12-17', 'https://statistique.ge.ch/statistique/tel/domaines/05/05_04/T_05_04_2_03.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GE', 6621, 16666, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-geneve', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'GE', 6623, 26.46, 'CHF', DATE '2026-12-17', 'https://statistique.ge.ch/statistique/tel/domaines/05/05_04/T_05_04_2_03.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GE', 6623, 16046, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-le-grand-saconnex', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'GE', 6628, 24.71, 'CHF', DATE '2026-12-17', 'https://statistique.ge.ch/statistique/tel/domaines/05/05_04/T_05_04_2_03.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GE', 6628, 14534, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-lancy', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'GE', 6630, 23.53, 'CHF', DATE '2026-12-17', 'https://statistique.ge.ch/statistique/tel/domaines/05/05_04/T_05_04_2_03.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GE', 6630, 12250, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-meyrin', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'GE', 6631, 23.03, 'CHF', DATE '2026-12-17', 'https://statistique.ge.ch/statistique/tel/domaines/05/05_04/T_05_04_2_03.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GE', 6631, 12500, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-onex', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'GE', 6640, 23.71, 'CHF', DATE '2026-12-17', 'https://statistique.ge.ch/statistique/tel/domaines/05/05_04/T_05_04_2_03.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GE', 6640, 12946, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-thonex', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'GE', 6643, 21.84, 'CHF', DATE '2026-12-17', 'https://statistique.ge.ch/statistique/tel/domaines/05/05_04/T_05_04_2_03.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GE', 6643, 12254, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-vernier', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'GE', 6644, 24.84, 'CHF', DATE '2026-12-17', 'https://statistique.ge.ch/statistique/tel/domaines/05/05_04/T_05_04_2_03.xlsx', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GE', 6644, 11187, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-versoix', 'PRIVATE');
