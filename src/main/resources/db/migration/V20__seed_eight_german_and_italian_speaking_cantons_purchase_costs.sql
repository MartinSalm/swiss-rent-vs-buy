-- Verified on 2026-12-18. effective_from is the entry into force of the version of the law that was read.
--
-- Simplified on purpose: main rates only. As for the other cantons, the notary fee for the mortgage deed is not included.
-- Buyer's share: halved only where the law or the canton says that both parties share the cost (ZH, BL, BS).
--   Elsewhere the whole amount is charged to the buyer, although the parties may agree on another split.
--
-- Zürich, NotGebV (LS 243): no transfer tax. Deed of sale 1 per mille (no. 1.1.1), registration of the owner 1 per mille
--   (no. 2.2.1), both shared equally (NotG, LS 242, § 29). Registration of the mortgage 1 per mille (no. 2.3.1).
-- Bern, HStG (BSG 215.326.2): 1.8 % (art. 11), first CHF 800'000 exempt for a main residence (art. 11a and 11b).
--   Land registry (BSG 154.21, annex 4B): flat CHF 200 for the owner, CHF 120 for the mortgage.
--   Notary (BSG 169.81, annex 1): official range, its middle value is used, interpolated between the steps.
-- Luzern, HStG (SRL 645) § 6: 1.5 %. Land registry (SRL 228): 2 per mille of the price and of the mortgage.
--   Notary (SRL 258) § 21.
-- Basel-Stadt (SG 650.100): 3 %, 1.5 % for a home lived in for 6 years (§ 4), i.e. half of the price exempt.
--   Land registry (SG 211.110) § 51: 1 per mille of the price and of the mortgage. Notary (SG 292.400) no. 17.
--   Deed and registration are usually shared equally according to the tax office leaflet 32052 (2023-02-14).
-- Basel-Landschaft, StG (SGS 331) § 84: 2.5 %, half of it due by the buyer, who pays nothing for a home they live in (§ 82).
--   Land registry (SGS 211.71): CHF 300 for the owner, CHF 300 for the mortgage.
--   Notary (SGS 211.71 § 14): CHF 1'404 including the 8 % VAT of the time = CHF 1'300, shared equally (SGS 217.13 § 3).
-- St. Gallen, StG (sGS 811.1) art. 245: 1 %, levied by the municipality at a rate set by cantonal law.
--   Land registry (sGS 914.5) art. 8 and 10: 2 per mille up to CHF 2 million, then 0.5 per mille, CHF 10'000 at most;
--   mortgage 1 per mille, its CHF 2'000 cap (mortgage above 2 million) is not modelled.
--   The land registry also notarises the deed, for the same fee again (art. 5).
-- Aargau (SAR 725.100): no transfer tax. Land registry 4 per mille of the price, 1.5 per mille of the mortgage.
--   Notary (SAR 295.250) § 2: maximum tariff.
-- Ticino, LTORF (RL 216.200): no separate transfer tax. Registration of the owner 11 per mille, 13 per mille on the whole
--   price above CHF 2 million (art. 11), of a mortgage note 7 per mille (art. 25). Notary (RL 952.300) art. 5: maximum tariff.

INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url) VALUES
    ('LAND_REGISTRY_FEE_RATE',     'ZH', 0.0005, 'RATE', DATE '2024-01-01', 'https://www.zh.ch/de/politik-staat/gesetze-beschluesse/gesetzessammlung/zhlex-ls/erlass-243-2009_03_09-2009_07_01-123.html'),
    ('MORTGAGE_NOTE_FEE_RATE',     'ZH', 0.001,  'RATE', DATE '2024-01-01', 'https://www.zh.ch/de/politik-staat/gesetze-beschluesse/gesetzessammlung/zhlex-ls/erlass-243-2009_03_09-2009_07_01-123.html'),
    ('TRANSFER_TAX_CANTONAL_RATE', 'BE', 0.018,  'RATE', DATE '2023-04-01', 'https://www.belex.sites.be.ch/app/de/texts_of_law/215.326.2'),
    ('TRANSFER_TAX_CANTONAL_RATE', 'LU', 0.015,  'RATE', DATE '2025-01-01', 'https://srl.lu.ch/app/de/texts_of_law/645'),
    ('LAND_REGISTRY_FEE_RATE',     'LU', 0.002,  'RATE', DATE '2026-01-01', 'https://srl.lu.ch/app/de/texts_of_law/228'),
    ('MORTGAGE_NOTE_FEE_RATE',     'LU', 0.002,  'RATE', DATE '2026-01-01', 'https://srl.lu.ch/app/de/texts_of_law/228'),
    ('TRANSFER_TAX_CANTONAL_RATE', 'BS', 0.03,   'RATE', DATE '2014-07-01', 'https://www.gesetzessammlung.bs.ch/app/de/texts_of_law/650.100'),
    ('LAND_REGISTRY_FEE_RATE',     'BS', 0.0005, 'RATE', DATE '2025-05-01', 'https://www.gesetzessammlung.bs.ch/app/de/texts_of_law/211.110'),
    ('MORTGAGE_NOTE_FEE_RATE',     'BS', 0.001,  'RATE', DATE '2025-05-01', 'https://www.gesetzessammlung.bs.ch/app/de/texts_of_law/211.110'),
    ('TRANSFER_TAX_CANTONAL_RATE', 'BL', 0.0125, 'RATE', DATE '2023-01-01', 'https://bl.clex.ch/app/de/texts_of_law/331'),
    ('TRANSFER_TAX_CANTONAL_RATE', 'SG', 0.01,   'RATE', DATE '2026-01-01', 'https://www.gesetzessammlung.sg.ch/app/de/texts_of_law/811.1'),
    ('MORTGAGE_NOTE_FEE_RATE',     'SG', 0.001,  'RATE', DATE '2020-06-01', 'https://www.gesetzessammlung.sg.ch/app/de/texts_of_law/914.5'),
    ('LAND_REGISTRY_FEE_RATE',     'AG', 0.004,  'RATE', DATE '2020-01-01', 'https://gesetzessammlungen.ag.ch/app/de/texts_of_law/725.100'),
    ('MORTGAGE_NOTE_FEE_RATE',     'AG', 0.0015, 'RATE', DATE '2020-01-01', 'https://gesetzessammlungen.ag.ch/app/de/texts_of_law/725.100'),
    ('MORTGAGE_NOTE_FEE_RATE',     'TI', 0.007,  'RATE', DATE '2024-05-17', 'https://www.lexfind.ch/tol/22729/it');

INSERT INTO fee_scale (code, canton_code, minimum_fee, effective_from, source_url) VALUES
    ('NOTARY_SALE_FEE', 'ZH', 50,  DATE '2024-01-01', 'https://www.zh.ch/de/politik-staat/gesetze-beschluesse/gesetzessammlung/zhlex-ls/erlass-243-2009_03_09-2009_07_01-123.html'),
    ('NOTARY_SALE_FEE', 'BE', 0,   DATE '2022-03-01', 'https://www.belex.sites.be.ch/app/de/texts_of_law/169.81'),
    ('NOTARY_SALE_FEE', 'LU', 500, DATE '2022-01-01', 'https://srl.lu.ch/app/de/texts_of_law/258'),
    ('NOTARY_SALE_FEE', 'BS', 250, DATE '2016-07-01', 'https://www.gesetzessammlung.bs.ch/app/de/texts_of_law/292.400'),
    ('NOTARY_SALE_FEE', 'BL', 0,   DATE '2013-01-01', 'https://bl.clex.ch/app/de/texts_of_law/211.71'),
    ('NOTARY_SALE_FEE', 'SG', 200, DATE '2020-06-01', 'https://www.gesetzessammlung.sg.ch/app/de/texts_of_law/914.5'),
    ('NOTARY_SALE_FEE', 'AG', 300, DATE '2025-01-01', 'https://gesetzessammlungen.ag.ch/app/de/texts_of_law/295.250'),
    ('NOTARY_SALE_FEE', 'TI', 500, DATE '2015-07-01', 'https://www.lexfind.ch/tol/21246/it'),
    ('LAND_REGISTRY_FEE', 'BE', 0,   DATE '2020-08-01', 'https://www.belex.sites.be.ch/app/de/texts_of_law/154.21'),
    ('LAND_REGISTRY_FEE', 'BL', 0,   DATE '2013-01-01', 'https://bl.clex.ch/app/de/texts_of_law/211.71'),
    ('LAND_REGISTRY_FEE', 'SG', 200, DATE '2020-06-01', 'https://www.gesetzessammlung.sg.ch/app/de/texts_of_law/914.5'),
    ('LAND_REGISTRY_FEE', 'TI', 0,   DATE '2024-05-17', 'https://www.lexfind.ch/tol/22729/it'),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'BE', 0, DATE '2023-04-01', 'https://www.belex.sites.be.ch/app/de/texts_of_law/215.326.2'),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'BS', 0, DATE '2014-07-01', 'https://www.gesetzessammlung.bs.ch/app/de/texts_of_law/650.100'),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'BL', 0, DATE '2023-01-01', 'https://bl.clex.ch/app/de/texts_of_law/331');

INSERT INTO fee_scale_band (fee_scale_id, lower_bound, fixed_amount, rate)
SELECT fee_scale.id, band.lower_bound, band.fixed_amount, band.rate
FROM (VALUES
    ('NOTARY_SALE_FEE', 'ZH', 0, 0, 0.0005),
    ('NOTARY_SALE_FEE', 'BE', 0, 820, 0),
    ('NOTARY_SALE_FEE', 'BE', 100000, 0, 0.004),
    ('NOTARY_SALE_FEE', 'BE', 200000, 0, 0.00385),
    ('NOTARY_SALE_FEE', 'BE', 300000, 0, 0.0037),
    ('NOTARY_SALE_FEE', 'BE', 500000, 0, 0.0028),
    ('NOTARY_SALE_FEE', 'BE', 1000000, 0, 0.0021),
    ('NOTARY_SALE_FEE', 'BE', 1500000, 0, 0.0024),
    ('NOTARY_SALE_FEE', 'BE', 2000000, 0, 0.0017),
    ('NOTARY_SALE_FEE', 'BE', 5000000, 0, 0.00115),
    ('NOTARY_SALE_FEE', 'BE', 10000000, 0, 0.0008),
    ('NOTARY_SALE_FEE', 'BE', 20000000, 0, 0),
    ('NOTARY_SALE_FEE', 'LU', 0, 0, 0.003),
    ('NOTARY_SALE_FEE', 'LU', 500000, 0, 0.0025),
    ('NOTARY_SALE_FEE', 'LU', 1000000, 0, 0.002),
    ('NOTARY_SALE_FEE', 'LU', 5000000, 0, 0.001),
    ('NOTARY_SALE_FEE', 'LU', 10000000, 0, 0),
    ('NOTARY_SALE_FEE', 'BS', 0, 0, 0.00125),
    ('NOTARY_SALE_FEE', 'BS', 2000000, 0, 0.001),
    ('NOTARY_SALE_FEE', 'BS', 5000000, 0, 0.0005),
    ('NOTARY_SALE_FEE', 'BS', 10000000, 0, 0.000375),
    ('NOTARY_SALE_FEE', 'BL', 0, 650, 0),
    ('NOTARY_SALE_FEE', 'SG', 0, 0, 0.002),
    ('NOTARY_SALE_FEE', 'SG', 2000000, 0, 0.0005),
    ('NOTARY_SALE_FEE', 'SG', 14000000, 0, 0),
    ('NOTARY_SALE_FEE', 'AG', 0, 0, 0.004),
    ('NOTARY_SALE_FEE', 'AG', 600000, 0, 0.002),
    ('NOTARY_SALE_FEE', 'AG', 3000000, 0, 0.001),
    ('NOTARY_SALE_FEE', 'AG', 15800000, 0, 0),
    ('NOTARY_SALE_FEE', 'TI', 0, 0, 0.005),
    ('NOTARY_SALE_FEE', 'TI', 250000, 0, 0.004),
    ('NOTARY_SALE_FEE', 'TI', 500000, 0, 0.0035),
    ('NOTARY_SALE_FEE', 'TI', 750000, 0, 0.003),
    ('NOTARY_SALE_FEE', 'TI', 1000000, 0, 0.0025),
    ('NOTARY_SALE_FEE', 'TI', 2000000, 0, 0.002),
    ('NOTARY_SALE_FEE', 'TI', 5000000, 0, 0.001),
    ('NOTARY_SALE_FEE', 'TI', 10000000, 0, 0.0005),
    ('NOTARY_SALE_FEE', 'TI', 50000000, 0, 0),
    ('LAND_REGISTRY_FEE', 'BE', 0, 320, 0),
    ('LAND_REGISTRY_FEE', 'BL', 0, 600, 0),
    ('LAND_REGISTRY_FEE', 'SG', 0, 0, 0.002),
    ('LAND_REGISTRY_FEE', 'SG', 2000000, 0, 0.0005),
    ('LAND_REGISTRY_FEE', 'SG', 14000000, 0, 0),
    ('LAND_REGISTRY_FEE', 'TI', 0, 0, 0.011),
    ('LAND_REGISTRY_FEE', 'TI', 2000000, 4000, 0.013),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'BE', 0, 0, 1),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'BE', 800000, 0, 0),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'BS', 0, 0, 0.5),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'BL', 0, 0, 1)
) AS band (scale_code, canton_code, lower_bound, fixed_amount, rate)
JOIN fee_scale ON fee_scale.code = band.scale_code AND fee_scale.canton_code = band.canton_code;
