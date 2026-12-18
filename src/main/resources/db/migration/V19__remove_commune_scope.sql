-- The calculator works with cantonal values only: few communes had their own data, and it changed every year.
-- Commune rows are deleted first, otherwise they would become duplicates of the canton rows.

DELETE FROM parameter WHERE commune_bfs_number IS NOT NULL;

ALTER TABLE parameter DROP CONSTRAINT parameter_version_unique;
ALTER TABLE parameter DROP COLUMN commune_bfs_number;
ALTER TABLE parameter ADD CONSTRAINT parameter_version_unique
    UNIQUE NULLS NOT DISTINCT (code, canton_code, effective_from);

DROP TABLE commune;
