CREATE TABLE monitor (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name varchar(255) NOT NULL,
    ping_token uuid NOT NULL UNIQUE,
    interval_seconds integer NOT NULL CHECK (interval_seconds > 0),
    grace_seconds integer NOT NULL CHECK (grace_seconds >= 0),
    webhook_url varchar(255) NOT NULL,
    status varchar(255) NOT NULL,
    last_ping_at timestamp with time zone,
    created_at timestamp with time zone NOT NULL
);

CREATE TABLE incident (
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    monitor_id bigint NOT NULL REFERENCES monitor(id),
    opened_at timestamp with time zone NOT NULL,
    resolved_at timestamp with time zone
);

CREATE INDEX idx_incident_monitor ON incident(monitor_id);