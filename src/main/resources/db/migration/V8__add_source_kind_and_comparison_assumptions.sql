-- Verified on 2026-11-29. Growth rates are compound annual rates: (last / first)^(1 / years) - 1.
-- PRIVATE = no official source exists; the page flags these values as "estimation privée".

ALTER TABLE parameter
    ADD COLUMN source_kind VARCHAR(16) NOT NULL DEFAULT 'OFFICIAL' CHECK (source_kind IN ('OFFICIAL', 'PRIVATE'));

ALTER TABLE parameter DROP CONSTRAINT parameter_unit_check;
ALTER TABLE parameter ADD CONSTRAINT parameter_unit_check CHECK (unit IN ('RATE', 'YEARS', 'CHF'));

-- MORTGAGE_INTEREST_RATE: SNB cube zikrepro, fixed-rate mortgages 10 years, mean value, 2026-09: 2.2034058 %.
-- HOME_PRICE_GROWTH_RATE: OFS residential property price index (IMPI), privately owned apartments, transaction
--   prices, republished by the SNB (cube plimoinchq, series EW/TP3): 91.1885 (2017-Q1) -> 130.3286 (2026-Q3), 9.5 years.
--   Longest official series; it only starts in 2017.
-- RENT_GROWTH_RATE: OFS rent index, all bases (MPI multibasis, Aug 1939 = 100): 100 (1939-08) -> 1265.5 (2026-08), 87 years.
-- ETF_RETURN_RATE: MSCI World in CHF, net returns (dividends reinvested after withholding tax, before fund fees),
--   annualised since 1994-05-31, as of 2026-10-30: 6.63 %.
-- PILLAR2_INTEREST_RATE: BVG minimum interest rate, 1.25 % in 2026, 2 % from January 2027 (Federal Council, 2026-11-04).
-- MARKET_*_PER_M2: RealAdvisor, canton of Vaud, apartments, October 2026: median price CHF 9'654 per m2,
--   average rent CHF 418 per m2 and year (stored per month: 418 / 12).

INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url, source_kind) VALUES
    ('MORTGAGE_INTEREST_RATE',     NULL, 0.022034, 'RATE', DATE '2026-09-01', 'https://data.snb.ch/api/cube/zikrepro/data/json/en?dimSel=D0(M),D1(10)', 'OFFICIAL'),
    ('HOME_PRICE_GROWTH_RATE',     NULL, 0.03831,  'RATE', DATE '2026-07-01', 'https://data.snb.ch/api/cube/plimoinchq/data/csv/en', 'OFFICIAL'),
    ('RENT_GROWTH_RATE',           NULL, 0.02960,  'RATE', DATE '2026-08-01', 'https://dam-api.bfs.admin.ch/hub/api/dam/assets/36970609/master', 'OFFICIAL'),
    ('ETF_RETURN_RATE',            NULL, 0.0663,   'RATE', DATE '2026-10-30', 'https://www.msci.com/documents/10199/255599/msci-world-ex-switzerland-index-chf-net.pdf', 'PRIVATE'),
    ('PILLAR2_INTEREST_RATE',      NULL, 0.0125,   'RATE', DATE '2026-01-01', 'https://www.admin.ch/fr/newnsb/8DF8zxcfvu7l', 'OFFICIAL'),
    ('PILLAR2_INTEREST_RATE',      NULL, 0.02,     'RATE', DATE '2027-01-01', 'https://www.admin.ch/fr/newnsb/8DF8zxcfvu7l', 'OFFICIAL'),
    ('MARKET_PRICE_PER_M2',        'VD', 9654,     'CHF',  DATE '2026-10-01', 'https://realadvisor.ch/en/property-prices/canton-vaud', 'PRIVATE'),
    ('MARKET_RENT_PER_M2_MONTHLY', 'VD', 34.83,    'CHF',  DATE '2026-10-01', 'https://realadvisor.ch/en/property-prices/canton-vaud', 'PRIVATE');
