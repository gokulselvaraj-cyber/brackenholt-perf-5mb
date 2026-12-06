CREATE SCHEMA IF NOT EXISTS insurance;

CREATE TABLE insurance.policy (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    region VARCHAR(12),
    attempts INTEGER,
    expiry_date DATE,
    currency VARCHAR(40),
    limit_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    risk_band VARCHAR(12),
    active BOOLEAN,
    updated_at TIMESTAMPTZ,
    priority INTEGER,
    reference VARCHAR(40),
    term INTEGER,
    due_date DATE,
    reason_code VARCHAR(40),
    customer_id VARCHAR(40),
    note VARCHAR(40),
    external_id VARCHAR(40)
);

CREATE INDEX ix_policy_expiry_date ON insurance.policy (expiry_date);
CREATE INDEX ix_policy_currency ON insurance.policy (currency);
