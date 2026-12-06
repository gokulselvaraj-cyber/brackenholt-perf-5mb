CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.netting (
    id VARCHAR(36) PRIMARY KEY,
    active BOOLEAN,
    fee_amount NUMERIC(14,2),
    branch_code VARCHAR(40),
    external_id VARCHAR(40),
    currency VARCHAR(40),
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    risk_band VARCHAR(12),
    updated_at TIMESTAMPTZ,
    customer_id VARCHAR(40),
    term INTEGER,
    expiry_date DATE,
    status VARCHAR(12),
    reference VARCHAR(40),
    product_code VARCHAR(40),
    score INTEGER,
    account_id VARCHAR(40),
    due_date DATE,
    approved_by VARCHAR(40)
);

CREATE INDEX ix_netting_branch_code ON fx.netting (branch_code);
CREATE INDEX ix_netting_external_id ON fx.netting (external_id);
