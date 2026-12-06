CREATE SCHEMA IF NOT EXISTS fx;

CREATE TABLE fx.fx_quote (
    id VARCHAR(36) PRIMARY KEY,
    approved_by VARCHAR(40),
    reference VARCHAR(40),
    amount NUMERIC(14,2),
    updated_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    account_id VARCHAR(40),
    priority INTEGER,
    channel VARCHAR(12),
    region VARCHAR(12),
    external_id VARCHAR(40),
    currency VARCHAR(40),
    branch_code VARCHAR(40),
    due_date DATE,
    fee_amount NUMERIC(14,2),
    attempts INTEGER,
    customer_id VARCHAR(40),
    effective_date DATE,
    product_code VARCHAR(40),
    created_at TIMESTAMPTZ,
    limit_amount NUMERIC(14,2)
);

CREATE INDEX ix_fx_quote_approved_by ON fx.fx_quote (approved_by);
CREATE INDEX ix_fx_quote_reference ON fx.fx_quote (reference);
