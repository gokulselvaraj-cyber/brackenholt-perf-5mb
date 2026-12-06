CREATE SCHEMA IF NOT EXISTS rewards;

CREATE TABLE rewards.offer (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    expiry_date DATE,
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    priority INTEGER,
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    channel VARCHAR(12),
    risk_band VARCHAR(12),
    score INTEGER,
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    fee_amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    effective_date DATE,
    created_at TIMESTAMPTZ
);

CREATE INDEX ix_offer_expiry_date ON rewards.offer (expiry_date);
CREATE INDEX ix_offer_branch_code ON rewards.offer (branch_code);
