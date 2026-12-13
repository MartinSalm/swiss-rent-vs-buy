CREATE TABLE import_run (
    id            BIGSERIAL PRIMARY KEY,
    source        VARCHAR(64) NOT NULL,
    started_at    TIMESTAMPTZ NOT NULL,
    finished_at   TIMESTAMPTZ,
    status        VARCHAR(16) NOT NULL CHECK (status IN ('RUNNING', 'SUCCESS', 'SKIPPED', 'FAILED')),
    edition       VARCHAR(32),
    rows_inserted INTEGER     NOT NULL DEFAULT 0,
    rows_updated  INTEGER     NOT NULL DEFAULT 0,
    error_message TEXT
);

CREATE INDEX import_run_source_started_at ON import_run (source, started_at DESC);
