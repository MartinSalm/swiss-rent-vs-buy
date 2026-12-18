-- Verified on 2026-12-18. Same definition as the cantons of V18: official rent of a new lease, median asking price.
--
-- MARKET_RENT_PER_M2_MONTHLY: OFS Relevé structurel 2024, net monthly rent per m2 (without charges), 4-room flats, all leases
--   (table T 09.03.03.05), scaled to a lease shorter than 2 years in an existing building with the canton averages
--   (https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398538/master):
--     AG 15.8 x 1'541 / 1'494 = 16.30
--     BE 15.3 x 1'367 / 1'319 = 15.86
--     BL 17.6 x 1'592 / 1'528 = 18.34
--     BS 18.9 x 1'476 / 1'451 = 19.23
--     LU 16.0 x 1'532 / 1'500 = 16.34
--     SG 14.9 x 1'360 / 1'343 = 15.09
--     TI 14.0 x 1'258 / 1'245 = 14.15
--     ZH 19.5 x 1'853 / 1'768 = 20.44
-- MARKET_PRICE_PER_M2: Neho (Lookmove listings), median asking price per m2 of apartments, updated 2026-10-31.
--   Ticino has no Neho page: RealAdvisor (listings, past sales and valuations), apartments, November 2026.

INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url, source_kind) VALUES
    ('MARKET_RENT_PER_M2_MONTHLY', 'AG', 16.30, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'AG', 8417, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-argovie-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'BE', 15.86, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'BE', 7431, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-berne-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'BL', 18.34, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'BL', 10161, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-bale-campagne-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'BS', 19.23, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'BS', 11778, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-bale-ville-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'LU', 16.34, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'LU', 8888, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-lucerne-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'SG', 15.09, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'SG', 7766, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-saint-gall-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'TI', 14.15, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'TI', 7412, 'CHF', DATE '2026-12-18', 'https://realadvisor.ch/fr/prix-m2-immobilier/canton-tessin', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'ZH', 20.44, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'ZH', 12659, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-zuerich-canton', 'PRIVATE');
