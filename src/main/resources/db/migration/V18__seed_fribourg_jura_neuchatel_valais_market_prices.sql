-- Verified on 2026-12-17. Same definition as Vaud (V11) and Geneva (V15): official rent of a new lease, median asking price.
--
-- MARKET_RENT_PER_M2_MONTHLY: OFS Relevé structurel 2024, net monthly rent per m2 (without charges), 4-room flats, all leases
--   (table T 09.03.03.05), scaled to a lease shorter than 2 years in an existing building with the canton averages
--   (https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398538/master):
--     Fribourg  14.7 x 1'359 / 1'328 = 15.04
--     Jura      12.5 x 1'035 /   999 = 12.95
--     Neuchâtel 13.6 x 1'133 / 1'091 = 14.12
--     Valais    13.8 x 1'223 / 1'227 = 13.76
-- MARKET_PRICE_PER_M2: Neho (Lookmove listings), median asking price per m2 of apartments, updated 2026-10-31.

INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url, source_kind) VALUES
    ('MARKET_RENT_PER_M2_MONTHLY', 'FR', 15.04, 'CHF', DATE '2026-12-17', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'FR', 7376, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-fribourg-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'JU', 12.95, 'CHF', DATE '2026-12-17', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'JU', 5225, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-jura-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'NE', 14.12, 'CHF', DATE '2026-12-17', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'NE', 6933, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-neuchatel-canton', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VS', 13.76, 'CHF', DATE '2026-12-17', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36398449/master', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2', 'VS', 6572, 'CHF', DATE '2026-12-17', 'https://neho.ch/fr/prix-m2-valais-canton', 'PRIVATE');
