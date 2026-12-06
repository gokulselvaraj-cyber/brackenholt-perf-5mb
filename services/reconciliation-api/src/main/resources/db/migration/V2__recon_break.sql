CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.recon_break (
    id VARCHAR(36) PRIMARY KEY,
    reference VARCHAR(40),
    external_id VARCHAR(40),
    account_id VARCHAR(40),
    score INTEGER,
    priority INTEGER,
    expiry_date DATE,
    fee_amount NUMERIC(14,2),
    customer_id VARCHAR(40),
    currency VARCHAR(40),
    effective_date DATE,
    reason_code VARCHAR(40),
    term INTEGER,
    channel VARCHAR(12),
    branch_code VARCHAR(40),
    limit_amount NUMERIC(14,2),
    region VARCHAR(12),
    amount NUMERIC(14,2),
    active BOOLEAN,
    risk_band VARCHAR(12),
    rate_percent NUMERIC(6,3)
);

CREATE INDEX ix_recon_break_reference ON reconciliation.recon_break (reference);
CREATE INDEX ix_recon_break_external_id ON reconciliation.recon_break (external_id);
