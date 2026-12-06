CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_trade (
    id VARCHAR(36) PRIMARY KEY,
    risk_band VARCHAR(12),
    status VARCHAR(12),
    amount NUMERIC(14,2),
    note VARCHAR(40),
    score INTEGER,
    external_id VARCHAR(40),
    branch_code VARCHAR(40),
    attempts INTEGER,
    customer_id VARCHAR(40),
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    term INTEGER,
    effective_date DATE,
    created_at TIMESTAMPTZ,
    priority INTEGER,
    currency VARCHAR(40),
    expiry_date DATE,
    due_date DATE,
    active BOOLEAN
);

CREATE INDEX ix_fx_trade_note ON fx.fx_trade (note);
CREATE INDEX ix_fx_trade_external_id ON fx.fx_trade (external_id);
