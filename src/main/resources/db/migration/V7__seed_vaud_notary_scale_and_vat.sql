-- Verified on 2026-11-29.
-- Notary: TNo (BLV 178.11.2) art. 14 base scale for immediate-execution acts, art. 7 marginal calculation,
-- consolidated state at 01.03.2016 (in force).
-- VAT: standard rate since 2024-01-01 (Federal Council, AHV 21 financing).

INSERT INTO fee_scale (code, canton_code, minimum_fee, effective_from, source_url) VALUES
    ('NOTARY_SALE_FEE', 'VD', 300, DATE '2016-03-01', 'https://www.lexfind.ch/tolv/128180/fr');

INSERT INTO fee_scale_band (fee_scale_id, lower_bound, rate)
SELECT fee_scale.id, band.lower_bound, band.rate
FROM fee_scale
CROSS JOIN (VALUES
    (0,        0.007),
    (100000,   0.004),
    (300000,   0.0025),
    (500000,   0.002),
    (750000,   0.0015),
    (1000000,  0.0015),
    (2500000,  0.001),
    (10000000, 0.0005),
    (20000000, 0.00025)) AS band (lower_bound, rate)
WHERE fee_scale.code = 'NOTARY_SALE_FEE' AND fee_scale.canton_code = 'VD' AND fee_scale.effective_from = DATE '2016-03-01';

INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url) VALUES
    ('VAT_RATE', NULL, 0.081, 'RATE', DATE '2024-01-01', 'https://www.admin.ch/de/nsb?id=92155');
