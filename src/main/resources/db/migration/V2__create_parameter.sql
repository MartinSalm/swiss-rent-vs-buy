CREATE TABLE parameter (
    id             BIGSERIAL PRIMARY KEY,
    code           VARCHAR(64)   NOT NULL,
    canton_code    CHAR(2)       REFERENCES canton (code),
    value          NUMERIC(12,6) NOT NULL,
    unit           VARCHAR(16)   NOT NULL CHECK (unit IN ('RATE', 'YEARS')),
    effective_from DATE          NOT NULL,
    source_url     TEXT          NOT NULL,
    CONSTRAINT parameter_version_unique UNIQUE NULLS NOT DISTINCT (code, canton_code, effective_from)
);
