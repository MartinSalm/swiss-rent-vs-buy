-- Values verified on 2026-11-21. When a source gives no entry-into-force date, effective_from is the verification date.

INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url) VALUES
    ('MIN_OWN_FUNDS_RATE',      NULL, 0.20,     'RATE',  DATE '2025-05-22', 'https://www.finma.ch/de/~/media/finma/dokumente/dokumentencenter/myfinma/4dokumentation/finma-aufsichtsmitteilungen/20250522-finma-aufsichtsmitteilung-02-2025.pdf'),
    ('NOTIONAL_INTEREST_RATE',  NULL, 0.05,     'RATE',  DATE '2025-05-22', 'https://www.finma.ch/de/~/media/finma/dokumente/dokumentencenter/myfinma/4dokumentation/finma-aufsichtsmitteilungen/20250522-finma-aufsichtsmitteilung-02-2025.pdf'),
    ('MAINTENANCE_RATE',        NULL, 0.008,    'RATE',  DATE '2025-05-22', 'https://www.finma.ch/de/~/media/finma/dokumente/dokumentencenter/myfinma/4dokumentation/finma-aufsichtsmitteilungen/20250522-finma-aufsichtsmitteilung-02-2025.pdf'),
    ('MAX_INCOME_RATIO',        NULL, 0.33,     'RATE',  DATE '2025-05-22', 'https://www.finma.ch/de/~/media/finma/dokumente/dokumentencenter/myfinma/4dokumentation/finma-aufsichtsmitteilungen/20250522-finma-aufsichtsmitteilung-02-2025.pdf'),
    ('MIN_HARD_EQUITY_RATE',    NULL, 0.10,     'RATE',  DATE '2025-01-01', 'https://www.finma.ch/de/~/media/finma/dokumente/dokumentencenter/myfinma/4dokumentation/selbstregulierung/sbvg_rl_hypofinanzierungen_20231213.pdf'),
    ('AMORTIZATION_TARGET_LTV', NULL, 0.666667, 'RATE',  DATE '2025-01-01', 'https://www.finma.ch/de/~/media/finma/dokumente/dokumentencenter/myfinma/4dokumentation/selbstregulierung/sbvg_rl_hypofinanzierungen_20231213.pdf'),
    ('AMORTIZATION_YEARS',      NULL, 15,       'YEARS', DATE '2025-01-01', 'https://www.finma.ch/de/~/media/finma/dokumente/dokumentencenter/myfinma/4dokumentation/selbstregulierung/sbvg_rl_hypofinanzierungen_20231213.pdf'),
    ('TRANSFER_TAX_CANTONAL_RATE', 'VD', 0.022,  'RATE', DATE '2026-11-21', 'https://www.vd.ch/etat-droit-finances/impots/impots-pour-les-individus/les-impots-les-differents-types-dimpots/autres-impots/droit-de-mutation-achat'),
    ('TRANSFER_TAX_COMMUNAL_RATE', 'VD', 0.011,  'RATE', DATE '2026-11-21', 'https://www.vd.ch/etat-droit-finances/impots/impots-pour-les-individus/les-impots-les-differents-types-dimpots/autres-impots/droit-de-mutation-achat'),
    ('LAND_REGISTRY_FEE_RATE',     'VD', 0.0015, 'RATE', DATE '2013-01-01', 'https://www.lexfind.ch/tolv/114725/fr'),
    ('MORTGAGE_NOTE_FEE_RATE',     'VD', 0.0015, 'RATE', DATE '2013-01-01', 'https://www.lexfind.ch/tolv/114725/fr');
