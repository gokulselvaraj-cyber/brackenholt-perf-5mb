CREATE SCHEMA IF NOT EXISTS savings;

CREATE TABLE savings.maturity (
    id VARCHAR(36) PRIMARY KEY,
    region VARCHAR(12),
    note VARCHAR(40),
    approved_by VARCHAR(40),
    branch_code VARCHAR(40),
    reason_code VARCHAR(40),
    channel VARCHAR(12),
    customer_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    created_at TIMESTAMPTZ,
    risk_band VARCHAR(12),
    product_code VARCHAR(40),
    fee_amount NUMERIC(14,2),
    limit_amount NUMERIC(14,2),
    reference VARCHAR(40),
    account_id VARCHAR(40),
    attempts INTEGER,
    status VARCHAR(12),
    priority INTEGER,
    currency VARCHAR(40),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_maturity_note ON savings.maturity (note);
CREATE INDEX ix_maturity_approved_by ON savings.maturity (approved_by);
