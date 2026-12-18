-- fixed_amount is added once the amount exceeds the lower bound of the band. With it, marginal bands also describe:
--   a flat fee per bracket (rate 0, fixed_amount = increase compared with the previous bracket);
--   a rate on the whole amount (fixed_amount = lower bound x increase of the rate);
--   a maximum fee (last band with rate 0).

ALTER TABLE fee_scale_band ADD COLUMN fixed_amount NUMERIC(14,2) NOT NULL DEFAULT 0;
