CREATE SCHEMA IF NOT EXISTS collections;

CREATE TABLE collections.arrear (
    id VARCHAR(36) PRIMARY KEY,
    currency VARCHAR(40),
    reason_code VARCHAR(40),
    region VARCHAR(12),
    product_code VARCHAR(40),
    external_id VARCHAR(40),
    priority INTEGER,
    approved_by VARCHAR(40),
    amount NUMERIC(14,2),
    channel VARCHAR(12),
    updated_at TIMESTAMPTZ,
    score INTEGER,
    rate_percent NUMERIC(6,3),
    expiry_date DATE,
    term INTEGER,
    attempts INTEGER,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    limit_amount NUMERIC(14,2),
    due_date DATE,
    effective_date DATE
);

CREATE INDEX ix_arrear_currency ON collections.arrear (currency);
CREATE INDEX ix_arrear_reason_code ON collections.arrear (reason_code);
