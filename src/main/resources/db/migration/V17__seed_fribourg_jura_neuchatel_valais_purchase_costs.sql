-- Verified on 2026-12-17. When a source gives no entry-into-force date, effective_from is the verification date.
--
-- Fribourg, LDMG (RSF 635.1.1): transfer tax 1.5 % (art. 21), mortgage tax 0.75 % (art. 23).
--   Communes add up to 100 % of the cantonal tax (art. 22): this legal maximum is used, some communes charge less.
--   First home used as main residence (art. 19a): CHF 500'000 of the price is exempt up to CHF 1 million, then
--   CHF 250'000 up to CHF 1.5 million.
--   Land registry (RSF 214.5.16): CHF 120 for the transfer and CHF 100 for the mortgage, whatever the amounts.
-- Neuchâtel, LDMI (RSN 635.0): 3.3 % (art. 6), 2.2 % for a main residence (art. 11), i.e. one third of the price exempt.
--   Land registry, LERF (RSN 215.411.6) art. 9 and 10. The lower mortgage rate above CHF 2 million is not modelled.
--   Notary (RSN 166.31) no. 54: flat fee per bracket.
-- Valais, LDM (RS 643.1): transfer tax on the whole price, 1 % up to CHF 500'000, 1.3 % up to 1 million, 1.5 % above
--   (art. 14), mortgage tax 0.2 % (art. 16). Communes add up to 50 % of the cantonal tax (art. 15): this
--   legal maximum is used. According to the official list "LDM - taux additionnels" of 2026-11-17, most communes apply
--   it and others charge nothing.
--   Land registry, ORF (RS 211.611) art. 32. The CHF 2'500 cap on the mortgage fee (mortgage above 2.5 million) is not modelled.
-- Jura, RSJU 215.326.2: transfer tax 2.5 % up to CHF 1 million, 3.2 % on the part above (art. 6), mortgage tax 0.35 % (art. 13).
--   Land registry (RSJU 176.331) art. 6 and 7. Notary (RSJU 189.61) art. 9.

INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url) VALUES
    ('TRANSFER_TAX_CANTONAL_RATE', 'FR', 0.015, 'RATE', DATE '2026-12-17', 'https://bdlf.fr.ch/app/fr/texts_of_law/635.1.1'),
    ('TRANSFER_TAX_COMMUNAL_RATE', 'FR', 0.015, 'RATE', DATE '2026-12-17', 'https://bdlf.fr.ch/app/fr/texts_of_law/635.1.1'),
    ('MORTGAGE_REGISTRATION_TAX_RATE', 'FR', 0.0075, 'RATE', DATE '2026-12-17', 'https://bdlf.fr.ch/app/fr/texts_of_law/635.1.1'),
    ('TRANSFER_TAX_CANTONAL_RATE', 'NE', 0.033, 'RATE', DATE '2026-12-17', 'https://rsn.ne.ch/DATA/program/books/rsne/htm/635.0.htm'),
    ('MORTGAGE_NOTE_FEE_RATE', 'NE', 0.002, 'RATE', DATE '2026-12-17', 'https://rsn.ne.ch/DATA/program/books/rsne/htm/215.411.6.htm'),
    ('MORTGAGE_REGISTRATION_TAX_RATE', 'VS', 0.002, 'RATE', DATE '2026-12-17', 'https://lex.vs.ch/app/fr/texts_of_law/643.1'),
    ('MORTGAGE_NOTE_FEE_RATE', 'VS', 0.001, 'RATE', DATE '2025-10-01', 'https://lex.vs.ch/app/fr/texts_of_law/211.611'),
    ('TRANSFER_TAX_COMMUNAL_SHARE', 'VS', 0.50, 'RATE', DATE '2026-12-17', 'https://www.vs.ch/web/srf/inscription-au-registre-foncier'),
    ('LAND_REGISTRY_FEE_RATE', 'JU', 0.0015, 'RATE', DATE '2026-12-17', 'https://rsju.jura.ch/fr/viewdocument.html?idn=20021&id=37773'),
    ('MORTGAGE_NOTE_FEE_RATE', 'JU', 0.001, 'RATE', DATE '2026-12-17', 'https://rsju.jura.ch/fr/viewdocument.html?idn=20021&id=37773'),
    ('MORTGAGE_REGISTRATION_TAX_RATE', 'JU', 0.0035, 'RATE', DATE '2026-12-17', 'https://rsju.jura.ch/fr/viewdocument.html?idn=20037&id=33943');

INSERT INTO fee_scale (code, canton_code, minimum_fee, effective_from, source_url) VALUES
    ('TRANSFER_TAX_CANTONAL', 'VS', 0, DATE '2026-12-17', 'https://lex.vs.ch/app/fr/texts_of_law/643.1'),
    ('TRANSFER_TAX_CANTONAL', 'JU', 30, DATE '2026-12-17', 'https://rsju.jura.ch/fr/viewdocument.html?idn=20037&id=33943'),
    ('LAND_REGISTRY_FEE', 'FR', 0, DATE '2018-12-01', 'https://bdlf.fr.ch/app/fr/texts_of_law/214.5.16'),
    ('LAND_REGISTRY_FEE', 'NE', 50, DATE '2026-12-17', 'https://rsn.ne.ch/DATA/program/books/rsne/htm/215.411.6.htm'),
    ('LAND_REGISTRY_FEE', 'VS', 100, DATE '2025-10-01', 'https://lex.vs.ch/app/fr/texts_of_law/211.611'),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'FR', 0, DATE '2024-01-01', 'https://bdlf.fr.ch/app/fr/texts_of_law/635.1.1'),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'NE', 0, DATE '2026-12-17', 'https://rsn.ne.ch/DATA/program/books/rsne/htm/635.0.htm'),
    ('NOTARY_SALE_FEE', 'FR', 0, DATE '2016-07-01', 'https://bdlf.fr.ch/app/fr/texts_of_law/261.16'),
    ('NOTARY_SALE_FEE', 'NE', 0, DATE '2015-05-13', 'https://rsn.ne.ch/DATA/program/books/rsne/htm/166.31.htm'),
    ('NOTARY_SALE_FEE', 'VS', 0, DATE '2011-01-01', 'https://lex.vs.ch/app/fr/texts_of_law/178.104'),
    ('NOTARY_SALE_FEE', 'JU', 200, DATE '2026-12-17', 'https://rsju.jura.ch/fr/viewdocument.html?idn=20029&id=37829');

INSERT INTO fee_scale_band (fee_scale_id, lower_bound, fixed_amount, rate)
SELECT fee_scale.id, band.lower_bound, band.fixed_amount, band.rate
FROM (VALUES
    ('TRANSFER_TAX_CANTONAL', 'VS', 0, 20, 0),
    ('TRANSFER_TAX_CANTONAL', 'VS', 50000, 480, 0.01),
    ('TRANSFER_TAX_CANTONAL', 'VS', 500000, 1500, 0.013),
    ('TRANSFER_TAX_CANTONAL', 'VS', 1000000, 2000, 0.015),
    ('TRANSFER_TAX_CANTONAL', 'JU', 0, 0, 0.025),
    ('TRANSFER_TAX_CANTONAL', 'JU', 1000000, 0, 0.032),
    ('LAND_REGISTRY_FEE', 'FR', 0, 220, 0),
    ('LAND_REGISTRY_FEE', 'NE', 0, 0, 0.0015),
    ('LAND_REGISTRY_FEE', 'NE', 800000, 0, 0.0008),
    ('LAND_REGISTRY_FEE', 'VS', 0, 0, 0.002),
    ('LAND_REGISTRY_FEE', 'VS', 2500000, 0, 0),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'FR', 0, 0, 1),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'FR', 500000, 0, 0),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'FR', 1000000, -250000, 0),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'FR', 1500000, -250000, 0),
    ('PRIMARY_RESIDENCE_BASE_REDUCTION', 'NE', 0, 0, 0.333333),
    ('NOTARY_SALE_FEE', 'FR', 0, 150, 0),
    ('NOTARY_SALE_FEE', 'FR', 5000, 0, 0.007),
    ('NOTARY_SALE_FEE', 'FR', 20000, 0, 0.005),
    ('NOTARY_SALE_FEE', 'FR', 50000, 0, 0.003),
    ('NOTARY_SALE_FEE', 'FR', 200000, 0, 0.002),
    ('NOTARY_SALE_FEE', 'FR', 2000000, 0, 0.001),
    ('NOTARY_SALE_FEE', 'FR', 5000000, 0, 0.0005),
    ('NOTARY_SALE_FEE', 'FR', 10090000, 0, 0),
    ('NOTARY_SALE_FEE', 'NE', 0, 800, 0),
    ('NOTARY_SALE_FEE', 'NE', 100000, 300, 0),
    ('NOTARY_SALE_FEE', 'NE', 200000, 300, 0),
    ('NOTARY_SALE_FEE', 'NE', 300000, 250, 0),
    ('NOTARY_SALE_FEE', 'NE', 400000, 250, 0),
    ('NOTARY_SALE_FEE', 'NE', 500000, 250, 0),
    ('NOTARY_SALE_FEE', 'NE', 600000, 200, 0),
    ('NOTARY_SALE_FEE', 'NE', 700000, 200, 0),
    ('NOTARY_SALE_FEE', 'NE', 800000, 200, 0),
    ('NOTARY_SALE_FEE', 'NE', 900000, 200, 0),
    ('NOTARY_SALE_FEE', 'NE', 1000000, 150, 0),
    ('NOTARY_SALE_FEE', 'NE', 1100000, 150, 0),
    ('NOTARY_SALE_FEE', 'NE', 1200000, 150, 0),
    ('NOTARY_SALE_FEE', 'NE', 1300000, 150, 0),
    ('NOTARY_SALE_FEE', 'NE', 1400000, 150, 0),
    ('NOTARY_SALE_FEE', 'NE', 1500000, 150, 0),
    ('NOTARY_SALE_FEE', 'NE', 1600000, 150, 0),
    ('NOTARY_SALE_FEE', 'NE', 1700000, 150, 0),
    ('NOTARY_SALE_FEE', 'NE', 1800000, 150, 0),
    ('NOTARY_SALE_FEE', 'NE', 1900000, 150, 0),
    ('NOTARY_SALE_FEE', 'NE', 2000000, 150, 0),
    ('NOTARY_SALE_FEE', 'NE', 2100000, 150, 0),
    ('NOTARY_SALE_FEE', 'NE', 2200000, 150, 0),
    ('NOTARY_SALE_FEE', 'NE', 2300000, 100, 0),
    ('NOTARY_SALE_FEE', 'NE', 2400000, 100, 0),
    ('NOTARY_SALE_FEE', 'NE', 2500000, 100, 0),
    ('NOTARY_SALE_FEE', 'NE', 2600000, 100, 0),
    ('NOTARY_SALE_FEE', 'NE', 2700000, 100, 0),
    ('NOTARY_SALE_FEE', 'NE', 2800000, 100, 0),
    ('NOTARY_SALE_FEE', 'NE', 2900000, 100, 0),
    ('NOTARY_SALE_FEE', 'NE', 3000000, 400, 0),
    ('NOTARY_SALE_FEE', 'NE', 3500000, 400, 0),
    ('NOTARY_SALE_FEE', 'NE', 4000000, 400, 0),
    ('NOTARY_SALE_FEE', 'NE', 4500000, 400, 0),
    ('NOTARY_SALE_FEE', 'NE', 5000000, 400, 0),
    ('NOTARY_SALE_FEE', 'NE', 5500000, 400, 0),
    ('NOTARY_SALE_FEE', 'NE', 6000000, 400, 0),
    ('NOTARY_SALE_FEE', 'NE', 6500000, 400, 0),
    ('NOTARY_SALE_FEE', 'NE', 7000000, 400, 0),
    ('NOTARY_SALE_FEE', 'NE', 7500000, 400, 0),
    ('NOTARY_SALE_FEE', 'NE', 8000000, 400, 0),
    ('NOTARY_SALE_FEE', 'VS', 0, 200, 0),
    ('NOTARY_SALE_FEE', 'VS', 5000, 0, 0.005),
    ('NOTARY_SALE_FEE', 'VS', 200000, 0, 0.004),
    ('NOTARY_SALE_FEE', 'VS', 500000, 0, 0.003),
    ('NOTARY_SALE_FEE', 'VS', 1000000, 0, 0.002),
    ('NOTARY_SALE_FEE', 'VS', 10000000, 0, 0.001),
    ('NOTARY_SALE_FEE', 'JU', 0, 0, 0.007),
    ('NOTARY_SALE_FEE', 'JU', 100000, 0, 0.005),
    ('NOTARY_SALE_FEE', 'JU', 300000, 0, 0.0035),
    ('NOTARY_SALE_FEE', 'JU', 500000, 0, 0.0025),
    ('NOTARY_SALE_FEE', 'JU', 750000, 0, 0.002),
    ('NOTARY_SALE_FEE', 'JU', 1000000, 0, 0.0015),
    ('NOTARY_SALE_FEE', 'JU', 2500000, 0, 0.001),
    ('NOTARY_SALE_FEE', 'JU', 10000000, 0, 0.0005),
    ('NOTARY_SALE_FEE', 'JU', 13450000, 0, 0)) AS band (code, canton_code, lower_bound, fixed_amount, rate)
JOIN fee_scale ON fee_scale.code = band.code AND fee_scale.canton_code = band.canton_code;
