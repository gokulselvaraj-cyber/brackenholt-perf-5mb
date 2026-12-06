CREATE SCHEMA IF NOT EXISTS branch;

CREATE TABLE branch.cash_drawer (
    id VARCHAR(36) PRIMARY KEY,
    created_at TIMESTAMPTZ,
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    region VARCHAR(12),
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    status VARCHAR(12),
    limit_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    customer_id VARCHAR(40),
    account_id VARCHAR(40),
    product_code VARCHAR(40),
    effective_date DATE,
    risk_band VARCHAR(12),
    term INTEGER,
    reference VARCHAR(40),
    score INTEGER,
    amount NUMERIC(14,2),
    priority INTEGER
);

CREATE INDEX ix_cash_drawer_external_id ON branch.cash_drawer (external_id);
CREATE INDEX ix_cash_drawer_expiry_date ON branch.cash_drawer (expiry_date);
