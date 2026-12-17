-- Verified on 2026-12-17. When a source gives no entry-into-force date, effective_from is the verification date.
--
-- TRANSFER_TAX_CANTONAL_RATE: LDE (D 3 30) art. 33, 3 %; no additional centimes (art. 49), no communal share.
-- MORTGAGE_REGISTRATION_TAX_RATE: LDE art. 84 and 85, 0.65 %, plus 110 additional centimes per franc
--   (LCACant, D 3 07, art. 4 b): 0.0065 x 2.10 = 0.01365.
-- LAND_REGISTRY_FEE_RATE, MORTGAGE_NOTE_FEE_RATE: REmORFDIT (E 1 50.06) art. 3 and 4, 0.21 % of the price and
--   0.085 % of the mortgage. Their caps (CHF 40'000 and 20'000) only apply above CHF 19 million and are not modelled.
-- PRIMARY_RESIDENCE_*: "Casatax", LDE art. 8A. Up to a maximum price, the transfer tax is reduced by a fixed amount
--   and the mortgage registration tax is halved. Both amounts are indexed every year on 1 March (RDE, D 3 30.03, art. 1).
-- NOTARY_SALE_FEE: REmNot (E 6 05.03) art. 10, marginal calculation (art. 2), consolidated state at 30.04.2015 (in force).

ALTER TABLE parameter ALTER COLUMN value TYPE NUMERIC(14,6);

INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url) VALUES
    ('TRANSFER_TAX_CANTONAL_RATE',                   'GE', 0.03,    'RATE', DATE '2026-12-17', 'https://silgeneve.ch/legis/data/rsg_d3_30.htm'),
    ('LAND_REGISTRY_FEE_RATE',                       'GE', 0.0021,  'RATE', DATE '2024-04-24', 'https://silgeneve.ch/legis/data/rsg_e1_50p06.htm'),
    ('MORTGAGE_NOTE_FEE_RATE',                       'GE', 0.00085, 'RATE', DATE '2024-04-24', 'https://silgeneve.ch/legis/data/rsg_e1_50p06.htm'),
    ('MORTGAGE_REGISTRATION_TAX_RATE',               'GE', 0.01365, 'RATE', DATE '2026-12-17', 'https://silgeneve.ch/legis/data/rsg_d3_30.htm'),
    ('PRIMARY_RESIDENCE_MAX_PRICE',                  'GE', 1394928, 'CHF',  DATE '2026-03-01', 'https://silgeneve.ch/legis/data/rsg_d3_30p03.htm'),
    ('PRIMARY_RESIDENCE_TRANSFER_TAX_REDUCTION',     'GE', 20924,   'CHF',  DATE '2026-03-01', 'https://silgeneve.ch/legis/data/rsg_d3_30p03.htm'),
    ('PRIMARY_RESIDENCE_MORTGAGE_TAX_REDUCTION_RATE', 'GE', 0.5,    'RATE', DATE '2026-03-01', 'https://silgeneve.ch/legis/data/rsg_d3_30.htm');

INSERT INTO fee_scale (code, canton_code, minimum_fee, effective_from, source_url) VALUES
    ('NOTARY_SALE_FEE', 'GE', 200, DATE '2015-04-30', 'https://silgeneve.ch/legis/data/rsg_e6_05p03.htm');

INSERT INTO fee_scale_band (fee_scale_id, lower_bound, rate)
SELECT fee_scale.id, band.lower_bound, band.rate
FROM fee_scale
CROSS JOIN (VALUES
    (0,        0.007),
    (200000,   0.006),
    (400000,   0.0045),
    (800000,   0.004),
    (1000000,  0.0035),
    (1500000,  0.003),
    (2000000,  0.0025),
    (3500000,  0.002),
    (5000000,  0.0015),
    (7500000,  0.001),
    (10000000, 0.00075),
    (20000000, 0.0005)) AS band (lower_bound, rate)
WHERE fee_scale.code = 'NOTARY_SALE_FEE' AND fee_scale.canton_code = 'GE' AND fee_scale.effective_from = DATE '2015-04-30';
