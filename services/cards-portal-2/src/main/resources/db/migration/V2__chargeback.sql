CREATE SCHEMA IF NOT EXISTS cards;

CREATE TABLE cards.chargeback (
    id VARCHAR(36) PRIMARY KEY,
    term INTEGER,
    attempts INTEGER,
    reference VARCHAR(40),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2),
    rate_percent NUMERIC(6,3),
    active BOOLEAN,
    risk_band VARCHAR(12),
    expiry_date DATE,
    priority INTEGER,
    effective_date DATE,
    approved_by VARCHAR(40),
    score INTEGER,
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    channel VARCHAR(12),
    account_id VARCHAR(40),
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40)
);

CREATE INDEX ix_chargeback_reference ON cards.chargeback (reference);
CREATE INDEX ix_chargeback_expiry_date ON cards.chargeback (expiry_date);
