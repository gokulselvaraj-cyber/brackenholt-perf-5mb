CREATE SCHEMA IF NOT EXISTS fraud;

CREATE TABLE fraud.risk_score (
    id VARCHAR(36) PRIMARY KEY,
    priority INTEGER,
    channel VARCHAR(12),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    account_id VARCHAR(40),
    active BOOLEAN,
    product_code VARCHAR(40),
    attempts INTEGER,
    term INTEGER,
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    region VARCHAR(12),
    reason_code VARCHAR(40),
    score INTEGER,
    expiry_date DATE,
    note VARCHAR(40),
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ
);

CREATE INDEX ix_risk_score_effective_date ON fraud.risk_score (effective_date);
CREATE INDEX ix_risk_score_account_id ON fraud.risk_score (account_id);
