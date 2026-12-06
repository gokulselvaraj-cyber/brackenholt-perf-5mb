CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_quote (
    id VARCHAR(36) PRIMARY KEY,
    external_id VARCHAR(40),
    expiry_date DATE,
    currency VARCHAR(40),
    due_date DATE,
    active BOOLEAN,
    term INTEGER,
    effective_date DATE,
    reason_code VARCHAR(40),
    account_id VARCHAR(40),
    channel VARCHAR(12),
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    amount NUMERIC(14,2),
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    note VARCHAR(40),
    attempts INTEGER,
    priority INTEGER
);

CREATE INDEX ix_fx_quote_external_id ON fx.fx_quote (external_id);
CREATE INDEX ix_fx_quote_expiry_date ON fx.fx_quote (expiry_date);
