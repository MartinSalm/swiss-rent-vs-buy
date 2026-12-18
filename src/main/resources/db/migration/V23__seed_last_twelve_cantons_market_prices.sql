-- Verified on 2026-12-18. Same definition as the cantons of V18 and V21: official rent of a new lease, median asking price.
--
-- MARKET_RENT_PER_M2_MONTHLY: OFS Relevé structurel 2024, net monthly rent per m2 (without charges), 4-room flats, all leases
--   (table T 09.03.03.05), scaled to a lease shorter than 2 years in an existing building with the canton averages
--   (https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398538/master):
--     AI 15.4 x 1'590 / 1'448 = 16.91
--     AR 14.6 x 1'365 / 1'320 = 15.10
--     GL 15.2 x 1'386 / 1'299 = 16.22
--     GR 15.6 x 1'381 / 1'368 = 15.75
--     NW 16.6 x 1'671 / 1'590 = 17.45
--     OW 15.2 x 1'517 / 1'449 = 15.91
--     SH 13.5 x 1'333 / 1'287 = 13.98
--     SO 14.3 x 1'317 / 1'281 = 14.70
--     SZ 17.3 x 1'732 / 1'719 = 17.43
--     TG 14.4 x 1'358 / 1'373 = 14.24
--     UR 13.5 x 1'267 / 1'219 = 14.03
--     ZG 20.3 x 2'113 / 2'024 = 21.19
-- MARKET_PRICE_PER_M2: Neho (Lookmove listings), median asking price per m2 of apartments, updated 2026-10-31.

INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url, source_kind) VALUES
    ('MARKET_RENT_PER_M2_MONTHLY', 'AI', 16.91, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'AI', 9137, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-appenzell-rhodes-interieures-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'AR', 15.10, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'AR', 7954, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-appenzell-rhodes-exterieures-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'GL', 16.22, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GL', 7899, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-glaris-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'GR', 15.75, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'GR', 9000, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-grisons-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'NW', 17.45, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'NW', 13461, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-nidwald-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'OW', 15.91, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'OW', 10904, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-obwald-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'SH', 13.98, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'SH', 8176, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-schaffhouse-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'SO', 14.70, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'SO', 6800, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-soleure-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'SZ', 17.43, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'SZ', 12898, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-schwytz-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'TG', 14.24, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'TG', 7744, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-thurgovie-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'UR', 14.03, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'UR', 8589, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-uri-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'ZG', 21.19, 'CHF', DATE '2026-12-18', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'ZG', 18795, 'CHF', DATE '2026-12-18', 'https://neho.ch/fr/prix-m2-zoug-canton', 'PRIVATE');
