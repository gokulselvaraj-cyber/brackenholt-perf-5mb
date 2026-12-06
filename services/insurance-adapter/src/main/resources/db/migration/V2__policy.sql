CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.policy (
    id VARCHAR(36) PRIMARY KEY,
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    term INTEGER,
    score INTEGER,
    due_date DATE,
    amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    status VARCHAR(12),
    expiry_date DATE,
    channel VARCHAR(12),
    note VARCHAR(40),
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    active BOOLEAN,
    product_code VARCHAR(40),
    attempts INTEGER,
    external_id VARCHAR(40),
    currency VARCHAR(40)
);

CREATE INDEX ix_policy_reason_code ON insurance.policy (reason_code);
CREATE INDEX ix_policy_due_date ON insurance.policy (due_date);
