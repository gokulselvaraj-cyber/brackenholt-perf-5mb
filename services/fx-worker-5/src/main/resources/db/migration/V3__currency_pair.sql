CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.currency_pair (
    id VARCHAR(36) PRIMARY KEY,
    product_code VARCHAR(40),
    region VARCHAR(12),
    attempts INTEGER,
    approved_by VARCHAR(40),
    currency VARCHAR(40),
    priority INTEGER,
    updated_at TIMESTAMPTZ,
    term INTEGER,
    created_at TIMESTAMPTZ,
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    effective_date DATE,
    risk_band VARCHAR(12),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    due_date DATE,
    channel VARCHAR(12),
    status VARCHAR(12),
    score INTEGER
);

CREATE INDEX ix_currency_pair_product_code ON fx.currency_pair (product_code);
CREATE INDEX ix_currency_pair_approved_by ON fx.currency_pair (approved_by);
