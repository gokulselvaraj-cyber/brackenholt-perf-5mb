CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.recon_break (
    id VARCHAR(36) PRIMARY KEY,
    channel VARCHAR(12),
    expiry_date DATE,
    branch_code VARCHAR(40),
    attempts INTEGER,
    created_at TIMESTAMPTZ,
    priority INTEGER,
    active BOOLEAN,
    account_id VARCHAR(40),
    reference VARCHAR(40),
    due_date DATE,
    reason_code VARCHAR(40),
    product_code VARCHAR(40),
    customer_id VARCHAR(40),
    risk_band VARCHAR(12),
    term INTEGER,
    amount NUMERIC(14,2),
    effective_date DATE,
    external_id VARCHAR(40),
    updated_at TIMESTAMPTZ,
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_recon_break_expiry_date ON reconciliation.recon_break (expiry_date);
CREATE INDEX ix_recon_break_branch_code ON reconciliation.recon_break (branch_code);
