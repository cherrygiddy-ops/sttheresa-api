-- V3: Simplify organization tables

-- Simplify Sub-Parish
ALTER TABLE sub_parishes
    DROP CONSTRAINT IF EXISTS uk_sub_parish_code;

ALTER TABLE sub_parishes
    DROP CONSTRAINT IF EXISTS fk_sub_parish_parish;

DROP INDEX IF EXISTS idx_sub_parishes_parish_id;

ALTER TABLE sub_parishes
    DROP COLUMN IF EXISTS code,
    DROP COLUMN IF EXISTS parish_id,
    DROP COLUMN IF EXISTS location,
    DROP COLUMN IF EXISTS phone_number;

ALTER TABLE sub_parishes
    ADD CONSTRAINT uk_sub_parish_name UNIQUE (name);


-- Simplify Small Christian Communities
ALTER TABLE small_christian_communities
    DROP CONSTRAINT IF EXISTS uk_scc_code;

ALTER TABLE small_christian_communities
    DROP COLUMN IF EXISTS code,
    DROP COLUMN IF EXISTS meeting_location,
    DROP COLUMN IF EXISTS phone_number;