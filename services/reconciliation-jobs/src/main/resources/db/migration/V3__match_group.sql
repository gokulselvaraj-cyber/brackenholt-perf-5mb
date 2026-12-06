CREATE SCHEMA IF NOT EXISTS reconciliation;

CREATE TABLE reconciliation.match_group (
    id VARCHAR(36) PRIMARY KEY,
    score INTEGER,
    fee_amount NUMERIC(14,2),
    account_id VARCHAR(40),
    priority INTEGER,
    reference VARCHAR(40),
    product_code VARCHAR(40),
    currency VARCHAR(40),
    approved_by VARCHAR(40),
    effective_date DATE,
    due_date DATE,
    risk_band VARCHAR(12),
    region VARCHAR(12),
    created_at TIMESTAMPTZ,
    active BOOLEAN,
    term INTEGER,
    updated_at TIMESTAMPTZ,
    attempts INTEGER,
    limit_amount NUMERIC(14,2),
    reason_code VARCHAR(40),
    channel VARCHAR(12)
);

CREATE INDEX ix_match_group_account_id ON reconciliation.match_group (account_id);
CREATE INDEX ix_match_group_reference ON reconciliation.match_group (reference);
