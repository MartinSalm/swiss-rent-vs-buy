CREATE TABLE commune (
    bfs_number  INTEGER      PRIMARY KEY,
    canton_code CHAR(2)      NOT NULL REFERENCES canton (code),
    name        VARCHAR(128) NOT NULL
);

ALTER TABLE parameter ADD COLUMN commune_bfs_number INTEGER REFERENCES commune (bfs_number);

ALTER TABLE parameter DROP CONSTRAINT parameter_version_unique;
ALTER TABLE parameter ADD CONSTRAINT parameter_version_unique
    UNIQUE NULLS NOT DISTINCT (code, canton_code, commune_bfs_number, effective_from);
