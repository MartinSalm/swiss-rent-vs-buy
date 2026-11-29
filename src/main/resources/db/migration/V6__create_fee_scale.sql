CREATE TABLE fee_scale (
    id             BIGSERIAL     PRIMARY KEY,
    code           VARCHAR(64)   NOT NULL,
    canton_code    CHAR(2)       NOT NULL REFERENCES canton (code),
    minimum_fee    NUMERIC(12,2) NOT NULL,
    effective_from DATE          NOT NULL,
    source_url     TEXT          NOT NULL,
    CONSTRAINT fee_scale_version_unique UNIQUE (code, canton_code, effective_from)
);

CREATE TABLE fee_scale_band (
    fee_scale_id BIGINT        NOT NULL REFERENCES fee_scale (id),
    lower_bound  NUMERIC(14,2) NOT NULL,
    rate         NUMERIC(12,6) NOT NULL,
    PRIMARY KEY (fee_scale_id, lower_bound)
);
