CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.netting (
    id VARCHAR(36) PRIMARY KEY,
    effective_date DATE,
    currency VARCHAR(40),
    note VARCHAR(40),
    approved_by VARCHAR(40),
    attempts INTEGER,
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    product_code VARCHAR(40),
    rate_percent NUMERIC(6,3),
    fee_amount NUMERIC(14,2),
    priority INTEGER,
    risk_band VARCHAR(12),
    due_date DATE,
    updated_at TIMESTAMPTZ,
    region VARCHAR(12),
    score INTEGER,
    limit_amount NUMERIC(14,2),
    status VARCHAR(12),
    channel VARCHAR(12),
    expiry_date DATE
);

CREATE INDEX ix_netting_effective_date ON fx.netting (effective_date);
CREATE INDEX ix_netting_currency ON fx.netting (currency);
