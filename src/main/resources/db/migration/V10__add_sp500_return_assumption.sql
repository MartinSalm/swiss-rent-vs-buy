-- Verified on 2026-11-29. Alternative ETF assumption for the comparison: S&P 500 in CHF over the same period
-- as MSCI World (1994-2026). No published figure exists (MSCI USA in CHF only since 2001, S&P DJI pages not
-- accessible), so it is computed from public primary data:
--   S&P 500 monthly price P and annual dividends D: Robert Shiller, ie_data.xls (shillerdata.com, saved 2026-11-16).
--   CHF per USD, monthly average: SNB cube devkum, USD1, M0 (https://data.snb.ch/api/cube/devkum/data/csv/en).
--   TR_USD_t = TR_USD_(t-1) x (P_t + D_t / 12) / P_(t-1);  TR_CHF_t = TR_USD_t x FX_t.
--   1994-05 (P 450.90, FX 1.413) -> 2026-09 (P 7669.41, FX 0.81926), 388 months: x17.676, 9.29 % per year.
-- Gross total return (dividends without withholding tax), unlike the net MSCI World figure.
-- Cross-check 2001-12 -> 2026-09: 6.97 % computed vs 6.29 % published for MSCI USA (CHF) net.

INSERT INTO parameter (code, canton_code, value, unit, effective_from, source_url, source_kind) VALUES
    ('SP500_RETURN_RATE', NULL, 0.0929, 'RATE', DATE '2026-09-30', 'https://shillerdata.com/', 'PRIVATE');
