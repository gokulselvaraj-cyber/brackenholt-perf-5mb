CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.claim (
    id VARCHAR(36) PRIMARY KEY,
    note VARCHAR(40),
    term INTEGER,
    expiry_date DATE,
    status VARCHAR(12),
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    effective_date DATE,
    attempts INTEGER,
    priority INTEGER,
    active BOOLEAN,
    score INTEGER,
    approved_by VARCHAR(40),
    created_at TIMESTAMPTZ,
    due_date DATE,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    reference VARCHAR(40),
    external_id VARCHAR(40),
    risk_band VARCHAR(12)
);

CREATE INDEX ix_claim_note ON insurance.claim (note);
CREATE INDEX ix_claim_expiry_date ON insurance.claim (expiry_date);
