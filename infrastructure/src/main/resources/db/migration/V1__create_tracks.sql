CREATE TABLE tracks (
    id              UUID PRIMARY KEY,
    title           VARCHAR(255) NOT NULL,
    description     TEXT,
    status          VARCHAR(20) NOT NULL,
    storage_key     VARCHAR(500),
    duration_seconds BIGINT,
    price           NUMERIC(19, 4),
    currency        VARCHAR(3),
    published_at    TIMESTAMPTZ,
    archived_at     TIMESTAMPTZ,
    archive_reason  TEXT,
    created_at      TIMESTAMPTZ NOT NULL,
    updated_at      TIMESTAMPTZ NOT NULL
);

CREATE TABLE track_tags (
    track_id UUID NOT NULL REFERENCES tracks(id) ON DELETE CASCADE,
    tag      VARCHAR(100) NOT NULL
);