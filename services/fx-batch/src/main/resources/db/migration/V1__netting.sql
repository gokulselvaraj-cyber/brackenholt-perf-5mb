CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.netting (
    id VARCHAR(36) PRIMARY KEY,
    customer_id VARCHAR(40),
    due_date DATE,
    currency VARCHAR(40),
    note VARCHAR(40),
    account_id VARCHAR(40),
    score INTEGER,
    reason_code VARCHAR(40),
    expiry_date DATE,
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3),
    amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    channel VARCHAR(12),
    active BOOLEAN,
    reference VARCHAR(40),
    limit_amount NUMERIC(14,2),
    approved_by VARCHAR(40),
    risk_band VARCHAR(12),
    product_code VARCHAR(40)
);

CREATE INDEX ix_netting_customer_id ON fx.netting (customer_id);
CREATE INDEX ix_netting_due_date ON fx.netting (due_date);
