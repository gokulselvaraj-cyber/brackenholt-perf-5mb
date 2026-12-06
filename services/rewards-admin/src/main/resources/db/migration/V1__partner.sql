CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.partner (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    term INTEGER,
    active BOOLEAN,
    rate_percent NUMERIC(6,3),
    due_date DATE,
    amount NUMERIC(14,2),
    attempts INTEGER,
    branch_code VARCHAR(40),
    status VARCHAR(12),
    channel VARCHAR(12),
    reference VARCHAR(40),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    expiry_date DATE,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    score INTEGER,
    region VARCHAR(12),
    fee_amount NUMERIC(14,2),
    risk_band VARCHAR(12)
);

CREATE INDEX ix_partner_effective_date ON rewards.partner (effective_date);
CREATE INDEX ix_partner_due_date ON rewards.partner (due_date);
