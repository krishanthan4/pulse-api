CREATE TABLE monitor{
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name varchar(100) NOT NULL,
    ping_token uuid NOT NULL UNIQUE,
    interval_seconds integer NOT NULL,CHECK (interval_seconds > 0),
    grace_seconds integer NOT NULL,CHECK (grace_seconds >= 0),
    webhook_url text NOT NULL,
    status varchar(20) NOT NULL,
    last_ping_at timestampz,
    created_at timestampz NOT NULL
}

CREATE TABLE incident{
    id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    monitor_id bigint NOT NULL REFERENCES monitor(id),
    opened_at timestampz NOT NULL,
    resolved_at timestampz
}

CREATED INDEX idx_incident_monitor ON incident(monitor_id);
