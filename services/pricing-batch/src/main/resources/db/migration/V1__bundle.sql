CREATE SCHEMA IF NOT EXISTS pricing;

CREATE TABLE pricing.bundle (
    id VARCHAR(36) PRIMARY KEY,
    account_id VARCHAR(40),
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    attempts INTEGER,
    risk_band VARCHAR(12),
    channel VARCHAR(12),
    effective_date DATE,
    currency VARCHAR(40),
    score INTEGER,
    amount NUMERIC(14,2),
    status VARCHAR(12),
    rate_percent NUMERIC(6,3),
    term INTEGER,
    external_id VARCHAR(40),
    approved_by VARCHAR(40),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    reason_code VARCHAR(40),
    active BOOLEAN,
    note VARCHAR(40)
);

CREATE INDEX ix_bundle_account_id ON pricing.bundle (account_id);
CREATE INDEX ix_bundle_effective_date ON pricing.bundle (effective_date);
