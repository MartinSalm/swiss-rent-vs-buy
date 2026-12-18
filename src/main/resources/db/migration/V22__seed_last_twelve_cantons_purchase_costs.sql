-- Verified on 2026-12-18. effective_from is the entry into force of the version of the law that was read,
-- or the verification date when the document gives none.
--
-- Simplified on purpose: main rates only. As for the other cantons, the notary fee for the mortgage deed is not included.
-- Buyer's share: halved only where the law says that both parties share the cost (OW, ZG land registry, AR transfer tax).
--   Elsewhere the whole amount is charged to the buyer, although the parties may agree on another split.
-- Cross-checked against the price supervisor's comparison of the 26 cantons for a CHF 1 million property (2023),
--   called "PUE report" below.
-- Not from an official tariff, shown as estimates on the site: UR notary, ZG notary, ZG and SZ land registry.
--
-- Appenzell Innerrhoden, StG (GS 640.000) art. 116 and 119: 1 %, due by the buyer. Fees (GS 172.513): deed 1 per mille
--   (art. 14), registration of the owner and of the mortgage 1 per mille each (art. 11).
-- Appenzell Ausserrhoden, StG (bGS 621.11) art. 235 and 238: 2 % at most, set by the municipality, shared equally unless
--   agreed otherwise (federal tax administration overview, 2022-11), so 1 %. Deed and registration together
--   1 per mille, CHF 200 to 4'000, half for each (bGS 153.2 no. 8). Mortgage 1 per mille.
-- Glarus: no transfer tax. Land registry (GS III B/7/1) art. 13: 3.5 per mille of the price, 3 per mille of the mortgage.
--   Deed (GS III B/3/2) art. A1-1.
-- Graubünden, GKStG (BR 720.200) art. 10 and 12: 2 % at most, set by the municipality, due by the buyer.
--   Deed (BR 210.370): 1 per mille to draft it (art. 15) and 1 per mille to notarise it (art. 16).
--   Land registry (BR 217.200): 1 per mille of the price and of the mortgage.
-- Nidwalden, StG (NG 521.1) art. 137: due by the buyer; 1 %. Deed (NG 268.12) § 20.
--   Land registry (NG 265.51) no. 2.6: 1 per mille, 2 per mille of the mortgage.
-- Obwalden, StG (GDB 641.4) art. 158 and 162: 1.5 %, shared equally. Deed (GDB 210.32) art. 7 and no. 12, and land registry
--   (GDB 213.61) art. 2 and 6, both shared equally. Mortgage 2 per mille, its lower steps above CHF 500'000 are not modelled.
-- Schaffhausen (SHR 211.433): no transfer tax. Deed 1 per mille (§ 13), registration 6 per mille (§ 14),
--   mortgage 2 per mille (§ 15).
-- Solothurn, StG (BGS 614.11): 2.2 % (§ 212) due by the buyer, nothing for a main home (§ 207 al. 1 let. g).
--   Deed and registration in one fee: CHF 1'600 plus 1 per mille above CHF 200'000, at most doubled.
--   Mortgage, deed and registration in one fee: CHF 350 plus 1 per mille above CHF 200'000, at most doubled. The land registry
--   scale holds CHF 700, the amount due from a mortgage of CHF 550'000.
-- Schwyz (SRSZ 213.512) § 5: no transfer tax. CHF 45 per CHF 50'000 of the price and of the mortgage.
--   Small registration fees depend on the case: about CHF 400 read on chart 1 of the PUE report.
-- Thurgau, StG (RB 640.1) § 140 and 141: 1 %, due by the buyer. GGG (RB 632.1) § 14: deed 1 per mille,
--   registration 4 per mille, mortgage 1.5 per mille.
-- Uri (GBT 2024-12-04): no transfer tax. 2 per mille of the price and of the mortgage. The notary tariff is the one of the
--   association of notaries (2015), no. 5.2: the rate applies to the whole price, with a minimum for each step.
-- Zug: no transfer tax. Both fees depend on the case (BGS 215.35 § 13 and 14: time spent; BGS 641.1 no. 89: CHF 300 to 4'000).
--   Amounts given by the cantonal land registry and read on chart 1 of the PUE report: deed about CHF 2'100,
--   registration about CHF 1'440 (2 h x CHF 180 x 4), shared equally (BGS 215.35 § 4).
--   The registration of the mortgage is charged by the hour and is not included.

INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url) VALUES
    ('TRANSFER_TAX_CANTONAL_RATE', 'AI', 0.01, 'RATE', DATE '2024-01-01', 'https://www.lexfind.ch/tol/697/de'),
    ('LAND_REGISTRY_FEE_RATE', 'AI', 0.001, 'RATE', DATE '2026-01-01', 'https://www.lexfind.ch/tol/1686/de'),
    ('MORTGAGE_NOTE_FEE_RATE', 'AI', 0.001, 'RATE', DATE '2026-01-01', 'https://www.lexfind.ch/tol/1686/de'),
    ('TRANSFER_TAX_COMMUNAL_RATE', 'AR', 0.01, 'RATE', DATE '2025-01-01', 'https://www.lexfind.ch/tol/2059/de'),
    ('MORTGAGE_NOTE_FEE_RATE', 'AR', 0.001, 'RATE', DATE '2018-01-01', 'https://www.lexfind.ch/tol/2307/de'),
    ('LAND_REGISTRY_FEE_RATE', 'GL', 0.0035, 'RATE', DATE '2026-01-01', 'https://www.lexfind.ch/tol/7506/de'),
    ('MORTGAGE_NOTE_FEE_RATE', 'GL', 0.003, 'RATE', DATE '2026-01-01', 'https://www.lexfind.ch/tol/7506/de'),
    ('TRANSFER_TAX_COMMUNAL_RATE', 'GR', 0.02, 'RATE', DATE '2025-01-01', 'https://www.lexfind.ch/tol/9689/de'),
    ('MORTGAGE_NOTE_FEE_RATE', 'GR', 0.001, 'RATE', DATE '2025-01-01', 'https://www.lexfind.ch/tol/9234/de'),
    ('TRANSFER_TAX_CANTONAL_RATE', 'NW', 0.01, 'RATE', DATE '2026-01-01', 'https://www.lexfind.ch/tol/32121/de'),
    ('MORTGAGE_NOTE_FEE_RATE', 'NW', 0.002, 'RATE', DATE '2025-01-01', 'https://www.lexfind.ch/tol/13012/de'),
    ('TRANSFER_TAX_CANTONAL_RATE', 'OW', 0.0075, 'RATE', DATE '2026-01-01', 'https://www.lexfind.ch/tol/13477/de'),
    ('MORTGAGE_NOTE_FEE_RATE', 'OW', 0.002, 'RATE', DATE '2022-01-01', 'https://www.lexfind.ch/tol/13416/de'),
    ('LAND_REGISTRY_FEE_RATE', 'SH', 0.006, 'RATE', DATE '2011-01-01', 'https://www.lexfind.ch/tol/14417/de'),
    ('MORTGAGE_NOTE_FEE_RATE', 'SH', 0.002, 'RATE', DATE '2011-01-01', 'https://www.lexfind.ch/tol/14417/de'),
    ('TRANSFER_TAX_CANTONAL_RATE', 'SO', 0.022, 'RATE', DATE '2025-01-01', 'https://www.lexfind.ch/tol/14917/de'),
    ('MORTGAGE_NOTE_FEE_RATE', 'SZ', 0.0009, 'RATE', DATE '2026-12-18', 'https://www.lexfind.ch/tol/16564/de'),
    ('TRANSFER_TAX_CANTONAL_RATE', 'TG', 0.01, 'RATE', DATE '2025-01-01', 'https://www.lexfind.ch/tol/18285/de'),
    ('MORTGAGE_NOTE_FEE_RATE', 'TG', 0.0015, 'RATE', DATE '2016-01-01', 'https://www.lexfind.ch/tol/17447/de'),
    ('MORTGAGE_NOTE_FEE_RATE', 'UR', 0.002, 'RATE', DATE '2025-01-01', 'https://www.ur.ch/_docn/44862/GBT_Tarif.pdf');

INSERT INTO fee_scale (code, canton_code, minimum_fee, effective_from, source_url) VALUES
    ('NOTARY_SALE_FEE', 'AI', 60, DATE '2026-01-01', 'https://www.lexfind.ch/tol/1686/de'),
    ('NOTARY_SALE_FEE', 'AR', 100, DATE '2018-01-01', 'https://www.lexfind.ch/tol/2307/de'),
    ('NOTARY_SALE_FEE', 'GL', 400, DATE '2009-01-01', 'https://www.lexfind.ch/tol/7547/de'),
    ('NOTARY_SALE_FEE', 'GR', 200, DATE '2024-01-01', 'https://www.lexfind.ch/tol/9270/de'),
    ('NOTARY_SALE_FEE', 'NW', 300, DATE '2016-01-01', 'https://www.lexfind.ch/tol/12990/de'),
    ('NOTARY_SALE_FEE', 'OW', 300, DATE '2026-12-18', 'https://www.lexfind.ch/tol/13874/de'),
    ('NOTARY_SALE_FEE', 'SH', 50, DATE '2011-01-01', 'https://www.lexfind.ch/tol/14417/de'),
    ('NOTARY_SALE_FEE', 'SO', 0, DATE '2025-01-01', 'https://so.ch/verwaltung/finanzdepartement/grundbuchaemter/preise/'),
    ('NOTARY_SALE_FEE', 'SZ', 0, DATE '2026-12-18', 'https://www.lexfind.ch/tol/16564/de'),
    ('NOTARY_SALE_FEE', 'TG', 100, DATE '2016-01-01', 'https://www.lexfind.ch/tol/17447/de'),
    ('NOTARY_SALE_FEE', 'UR', 500, DATE '2015-03-17', 'https://www.urilaw.ch/fileadmin/user_upload/documents/Notariatstarif-Uri.pdf'),
    ('NOTARY_SALE_FEE', 'ZG', 0, DATE '2026-12-18', 'https://web.archive.org/web/20240806202132/https://www.preisueberwacher.admin.ch/dam/pue/de/dokumente/studien/bericht_handaenderungen_liegenschaften.pdf.download.pdf/Bericht_Hand%C3%A4nderungen%20Liegenschaften.pdf'),
    ('LAND_REGISTRY_FEE', 'AR', 100, DATE '2018-01-01', 'https://www.lexfind.ch/tol/2307/de'),
    ('LAND_REGISTRY_FEE', 'GR', 50, DATE '2025-01-01', 'https://www.lexfind.ch/tol/9234/de'),
    ('LAND_REGISTRY_FEE', 'NW', 200, DATE '2025-01-01', 'https://www.lexfind.ch/tol/13012/de'),
    ('LAND_REGISTRY_FEE', 'OW', 50, DATE '2022-01-01', 'https://www.lexfind.ch/tol/13416/de'),
    ('LAND_REGISTRY_FEE', 'SO', 0, DATE '2025-01-01', 'https://so.ch/verwaltung/finanzdepartement/grundbuchaemter/preise/'),
    ('LAND_REGISTRY_FEE', 'SZ', 0, DATE '2026-12-18', 'https://web.archive.org/web/20240806202132/https://www.preisueberwacher.admin.ch/dam/pue/de/dokumente/studien/bericht_handaenderungen_liegenschaften.pdf.download.pdf/Bericht_Hand%C3%A4nderungen%20Liegenschaften.pdf'),
    ('LAND_REGISTRY_FEE', 'TG', 100, DATE '2016-01-01', 'https://www.lexfind.ch/tol/17447/de'),
    ('LAND_REGISTRY_FEE', 'UR', 50, DATE '2025-01-01', 'https://www.ur.ch/_docn/44862/GBT_Tarif.pdf'),
    ('LAND_REGISTRY_FEE', 'ZG', 0, DATE '2026-12-18', 'https://web.archive.org/web/20240806202132/https://www.preisueberwacher.admin.ch/dam/pue/de/dokumente/studien/bericht_handaenderungen_liegenschaften.pdf.download.pdf/Bericht_Hand%C3%A4nderungen%20Liegenschaften.pdf'),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'SO', 0, DATE '2025-01-01', 'https://www.lexfind.ch/tol/14917/de');

INSERT INTO fee_scale_band (fee_scale_id, lower_bound, fixed_amount, rate)
SELECT fee_scale.id, band.lower_bound, band.fixed_amount, band.rate
FROM (VALUES
    ('NOTARY_SALE_FEE', 'AI', 0, 0, 0.001),
    ('NOTARY_SALE_FEE', 'AR', 0, 0, 0.0005),
    ('NOTARY_SALE_FEE', 'AR', 4000000, 0, 0),
    ('NOTARY_SALE_FEE', 'GL', 0, 0, 0.003),
    ('NOTARY_SALE_FEE', 'GL', 200000, 0, 0.002),
    ('NOTARY_SALE_FEE', 'GL', 500000, 0, 0.001),
    ('NOTARY_SALE_FEE', 'GL', 5000000, 0, 0.0005),
    ('NOTARY_SALE_FEE', 'GR', 0, 0, 0.002),
    ('NOTARY_SALE_FEE', 'GR', 15000000, 0, 0),
    ('NOTARY_SALE_FEE', 'NW', 0, 0, 0.0025),
    ('NOTARY_SALE_FEE', 'NW', 200000, 0, 0.002),
    ('NOTARY_SALE_FEE', 'NW', 500000, 0, 0.0015),
    ('NOTARY_SALE_FEE', 'NW', 1000000, 0, 0.001),
    ('NOTARY_SALE_FEE', 'NW', 5000000, 0, 0.0005),
    ('NOTARY_SALE_FEE', 'OW', 0, 0, 0.0015),
    ('NOTARY_SALE_FEE', 'OW', 300000, 0, 0.001),
    ('NOTARY_SALE_FEE', 'OW', 600000, 0, 0.0005),
    ('NOTARY_SALE_FEE', 'SH', 0, 0, 0.001),
    ('NOTARY_SALE_FEE', 'SO', 0, 1600, 0),
    ('NOTARY_SALE_FEE', 'SO', 200000, 0, 0.001),
    ('NOTARY_SALE_FEE', 'SO', 1800000, 0, 0),
    ('NOTARY_SALE_FEE', 'SZ', 0, 0, 0.0009),
    ('NOTARY_SALE_FEE', 'SZ', 10000000, 0, 0.00045),
    ('NOTARY_SALE_FEE', 'SZ', 20000000, 0, 0),
    ('NOTARY_SALE_FEE', 'TG', 0, 0, 0.001),
    ('NOTARY_SALE_FEE', 'TG', 5000000, 0, 0),
    ('NOTARY_SALE_FEE', 'UR', 0, 0, 0.003),
    ('NOTARY_SALE_FEE', 'UR', 250000, 0, 0),
    ('NOTARY_SALE_FEE', 'UR', 300000, 0, 0.0025),
    ('NOTARY_SALE_FEE', 'UR', 1000000, 0, 0),
    ('NOTARY_SALE_FEE', 'UR', 1250000, 0, 0.002),
    ('NOTARY_SALE_FEE', 'UR', 5000000, 0, 0),
    ('NOTARY_SALE_FEE', 'ZG', 0, 2100, 0),
    ('LAND_REGISTRY_FEE', 'AR', 0, 0, 0.0005),
    ('LAND_REGISTRY_FEE', 'AR', 4000000, 0, 0),
    ('LAND_REGISTRY_FEE', 'GR', 0, 0, 0.001),
    ('LAND_REGISTRY_FEE', 'GR', 15000000, 0, 0),
    ('LAND_REGISTRY_FEE', 'NW', 0, 0, 0.001),
    ('LAND_REGISTRY_FEE', 'NW', 3000000, 0, 0.0005),
    ('LAND_REGISTRY_FEE', 'NW', 13000000, 0, 0),
    ('LAND_REGISTRY_FEE', 'OW', 0, 0, 0.00075),
    ('LAND_REGISTRY_FEE', 'OW', 1000000, 0, 0.0005),
    ('LAND_REGISTRY_FEE', 'OW', 14500000, 0, 0),
    ('LAND_REGISTRY_FEE', 'SO', 0, 700, 0),
    ('LAND_REGISTRY_FEE', 'SZ', 0, 400, 0),
    ('LAND_REGISTRY_FEE', 'TG', 0, 0, 0.004),
    ('LAND_REGISTRY_FEE', 'TG', 5000000, 0, 0),
    ('LAND_REGISTRY_FEE', 'UR', 0, 0, 0.002),
    ('LAND_REGISTRY_FEE', 'UR', 5000000, 0, 0),
    ('LAND_REGISTRY_FEE', 'ZG', 0, 720, 0),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'SO', 0, 0, 1)
) AS band (scale_code, canton_code, lower_bound, fixed_amount, rate)
JOIN fee_scale ON fee_scale.code = band.scale_code AND fee_scale.canton_code = band.canton_code;
