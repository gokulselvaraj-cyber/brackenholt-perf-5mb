CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.currency_pair (
    id VARCHAR(36) PRIMARY KEY,
    branch_code VARCHAR(40),
    currency VARCHAR(40),
    updated_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    amount NUMERIC(14,2),
    fee_amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    due_date DATE,
    score INTEGER,
    attempts INTEGER,
    rate_percent NUMERIC(6,3),
    priority INTEGER,
    account_id VARCHAR(40),
    customer_id VARCHAR(40),
    expiry_date DATE,
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    effective_date DATE,
    approved_by VARCHAR(40)
);

CREATE INDEX ix_currency_pair_branch_code ON fx.currency_pair (branch_code);
CREATE INDEX ix_currency_pair_currency ON fx.currency_pair (currency);
