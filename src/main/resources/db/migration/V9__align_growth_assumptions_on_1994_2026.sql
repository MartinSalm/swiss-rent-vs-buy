-- Verified on 2026-11-29. New versions so that home price growth, rent growth and the ETF return
-- (MSCI World CHF, since 1994-05-31) cover the same period. Compound annual rate: (last / first)^(1 / years) - 1.
-- HOME_PRICE_GROWTH_RATE: Wüest Partner asking prices, privately owned apartments, published by the SNB
--   (cube plimoinchq, series EW/AP): 113.35814212 (1994-Q2) -> 202.47697052 (2026-Q3), 32.25 years. The official
--   OFS IMPI series only starts in 2017, so this longer private series is used.
-- RENT_GROWTH_RATE: OFS rent index, all bases (MPI multibasis, Aug 1939 = 100): 833.6 (1994-05) -> 1265.5 (2026-10).

INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url, source_kind) VALUES
    ('HOME_PRICE_GROWTH_RATE', NULL, 0.01815, 'RATE', DATE '2026-11-29', 'https://data.snb.ch/api/cube/plimoinchq/data/csv/en', 'PRIVATE'),
    ('RENT_GROWTH_RATE',       NULL, 0.01296, 'RATE', DATE '2026-11-29', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36970609/master', 'OFFICIAL');
